package utilities;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class POMBuilderUI extends JFrame {

    private static final String WORKSPACE =
            "C:\\Users\\admin\\OneDrive\\Desktop\\Project_WorkSpace";

    private JComboBox<String> projectDropdown;
    private JComboBox<String> packageDropdown;
    private JTextField urlField;
    private JTextField classNameField;

    public POMBuilderUI() {
        setTitle("Selenium POM Builder");
        setSize(600, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(6, 1, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

   
        urlField = new JTextField();
        urlField.setBorder(BorderFactory.createTitledBorder("Enter URL"));
        form.add(urlField);

        // --- Class Name ---
        classNameField = new JTextField();
        classNameField.setBorder(BorderFactory.createTitledBorder("Enter POM Class Name"));
        form.add(classNameField);

        // --- Project dropdown ---
        projectDropdown = new JComboBox<>();
        projectDropdown.setBorder(BorderFactory.createTitledBorder("Select Project"));
        form.add(projectDropdown);

        // --- Package dropdown ---
        packageDropdown = new JComboBox<>();
        packageDropdown.setBorder(BorderFactory.createTitledBorder("Select Package"));
        form.add(packageDropdown);

        // Fill projects automatically
        loadProjects();

        // When project changes → load packages
        projectDropdown.addActionListener(e -> loadPackages());

        // --- Generate button ---
        JButton generateBtn = new JButton("Generate POM");
        generateBtn.addActionListener(e -> generatePOM());
        form.add(generateBtn);

        add(form, BorderLayout.CENTER);
    }

    
    private void loadProjects() {
        File ws = new File(WORKSPACE);
        if (!ws.exists()) return;

        File[] dirs = ws.listFiles(File::isDirectory);
        if (dirs == null) return;

        for (File f : dirs) {
            projectDropdown.addItem(f.getName());
        }
    }

   
    private void loadPackages() {
        packageDropdown.removeAllItems();

        String project = (String) projectDropdown.getSelectedItem();
        if (project == null) return;

        File pkgRoot = new File(WORKSPACE + "\\" + project + "\\src\\test\\java");

        List<String> allPkgs = new ArrayList<>();
        scanPackages(pkgRoot, "", allPkgs);

        for (String pkg : allPkgs) {
            packageDropdown.addItem(pkg);
        }
    }

    private void scanPackages(File dir, String base, List<String> list) {
        if (dir == null || !dir.exists()) return;

        File[] files = dir.listFiles();
        if (files == null) return;

        for (File f : files) {
            if (f.isDirectory()) {
                String pkg = base.isEmpty() ? f.getName() : base + "." + f.getName();
                list.add(pkg);
                scanPackages(f, pkg, list);
            }
        }
    }

    private void generatePOM() {
        String url = urlField.getText().trim();
        String className = classNameField.getText().trim();
        String pkg = (String) packageDropdown.getSelectedItem();
        String project = (String) projectDropdown.getSelectedItem();

        if (url.isEmpty() || className.isEmpty() || pkg == null) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        String outputPath = WORKSPACE + "\\" + project + "\\src\\test\\java\\" +
                pkg.replace(".", "\\");

        try {
            SeleniumPOMBuilder.generatePOM(url, className, pkg, outputPath);
            JOptionPane.showMessageDialog(this, "POM Generated Successfully!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new POMBuilderUI().setVisible(true));
    }
}



















//package utilities;
//
//import javax.swing.*;
//import java.awt.*;
//import java.io.File;
//import java.util.ArrayList;
//import java.util.List;
//
//public class POMBuilderUI {
//
//    private static final String WORKSPACE_PATH = "C:/Users/admin/OneDrive/Desktop/Project_WorkSpace/";
//
//    public static void main(String[] args) {
//        SwingUtilities.invokeLater(POMBuilderUI::createAndShowGUI);
//    }
//
//    private static void createAndShowGUI() {
//        JFrame frame = new JFrame("Selenium POM Builder");
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.setSize(550, 300);
//        frame.setLocationRelativeTo(null);
//        frame.setResizable(false);
//
//        JPanel panel = new JPanel(new GridBagLayout());
//        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
//        GridBagConstraints gbc = new GridBagConstraints();
//        gbc.insets = new Insets(5, 5, 5, 5);
//        gbc.fill = GridBagConstraints.HORIZONTAL;
//
//        // URL
//        JLabel urlLabel = new JLabel("Page URL:");
//        JTextField urlField = new JTextField();
//        gbc.gridx = 0; gbc.gridy = 0; panel.add(urlLabel, gbc);
//        gbc.gridx = 1; gbc.gridy = 0; gbc.gridwidth = 2; panel.add(urlField, gbc);
//
//        // Class Name
//        JLabel classLabel = new JLabel("Class Name:");
//        JTextField classField = new JTextField();
//        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1; panel.add(classLabel, gbc);
//        gbc.gridx = 1; gbc.gridy = 1; gbc.gridwidth = 2; panel.add(classField, gbc);
//
//        // Project Dropdown
//        JLabel projectLabel = new JLabel("Project:");
//        JComboBox<String> projectDropdown = new JComboBox<>();
//        List<String> projects = getProjects();
//        for (String p : projects) projectDropdown.addItem(p);
//        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1; panel.add(projectLabel, gbc);
//        gbc.gridx = 1; gbc.gridy = 2; gbc.gridwidth = 2; panel.add(projectDropdown, gbc);
//
//        // Package Dropdown
//        JLabel packageLabel = new JLabel("Package:");
//        JComboBox<String> packageDropdown = new JComboBox<>();
//        packageDropdown.setEditable(true);
//        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 1; panel.add(packageLabel, gbc);
//        gbc.gridx = 1; gbc.gridy = 3; gbc.gridwidth = 2; panel.add(packageDropdown, gbc);
//
//        // Folder path
//        JLabel folderLabel = new JLabel("Save Folder:");
//        JTextField folderField = new JTextField();
//        folderField.setEditable(false);
//        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 1; panel.add(folderLabel, gbc);
//        gbc.gridx = 1; gbc.gridy = 4; gbc.gridwidth = 2; panel.add(folderField, gbc);
//
//        // Update package dropdown and folder path when project changes
//        projectDropdown.addActionListener(e -> {
//            String selectedProject = (String) projectDropdown.getSelectedItem();
//            if (selectedProject != null) {
//                String projectPath = WORKSPACE_PATH + selectedProject + "/";
//                folderField.setText(projectPath + "src/test/java/"); // default save folder
//                List<String> packages = getPackages(new File(projectPath + "src/test/java/"));
//                packageDropdown.removeAllItems();
//                for (String pkg : packages) packageDropdown.addItem(pkg);
//                if (packages.isEmpty()) packageDropdown.addItem("pages"); // default
//            }
//        });
//
//        // Trigger initial population
//        if (!projects.isEmpty()) projectDropdown.setSelectedIndex(0);
//
//        // Generate Button
//        JButton generateBtn = new JButton("Generate POM");
//        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 3; panel.add(generateBtn, gbc);
//
//        generateBtn.addActionListener(e -> {
//            String url = urlField.getText().trim();
//            String className = classField.getText().trim();
//            String packageName = packageDropdown.getSelectedItem().toString().trim();
//            String folderPath = folderField.getText().trim();
//
//            if (url.isEmpty() || className.isEmpty() || packageName.isEmpty() || folderPath.isEmpty()) {
//                JOptionPane.showMessageDialog(frame, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
//                return;
//            }
//
//            new Thread(() -> {
//                try {
//                    SeleniumPOMBuilder.generatePOM(url, className, packageName, folderPath);
//                    JOptionPane.showMessageDialog(frame, "POM class generated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
//                } catch (Exception ex) {
//                    ex.printStackTrace();
//                    JOptionPane.showMessageDialog(frame, "Error generating POM:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
//                }
//            }).start();
//        });
//
//        frame.add(panel);
//        frame.setVisible(true);
//    }
//
//    // ----------------- Helpers -----------------
//
//    private static List<String> getProjects() {
//        List<String> projectList = new ArrayList<>();
//        File workspace = new File(WORKSPACE_PATH);
//        if (workspace.exists() && workspace.isDirectory()) {
//            for (File f : workspace.listFiles()) {
//                if (f.isDirectory()) projectList.add(f.getName());
//            }
//        }
//        return projectList;
//    }
//
//    private static List<String> getPackages(File srcFolder) {
//        List<String> packages = new ArrayList<>();
//        if (!srcFolder.exists()) return packages;
//
//        File[] dirs = srcFolder.listFiles(File::isDirectory);
//        if (dirs != null) {
//            for (File d : dirs) {
//                packages.add(d.getName()); // simple package names; for nested packages, could traverse recursively
//            }
//        }
//        return packages;
//    }
//}
//
//
//
//
////package utilities;
////
////import javax.swing.*;
////import java.awt.*;
////import java.awt.event.ActionEvent;
////import java.io.File;
////
////public class POMBuilderUI {
////
////    public static void main(String[] args) {
////        SwingUtilities.invokeLater(POMBuilderUI::createAndShowGUI);
////    }
////
////    private static void createAndShowGUI() {
////        // Frame
////        JFrame frame = new JFrame("Selenium POM Builder");
////        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
////        frame.setSize(450, 300);
////        frame.setLocationRelativeTo(null);
////        frame.setResizable(false);
////
////        // Panel
////        JPanel panel = new JPanel();
////        panel.setLayout(new GridBagLayout());
////        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
////        GridBagConstraints gbc = new GridBagConstraints();
////        gbc.insets = new Insets(5, 5, 5, 5);
////        gbc.fill = GridBagConstraints.HORIZONTAL;
////
////        // URL
////        JLabel urlLabel = new JLabel("Page URL:");
////        JTextField urlField = new JTextField();
////        gbc.gridx = 0; gbc.gridy = 0; panel.add(urlLabel, gbc);
////        gbc.gridx = 1; gbc.gridy = 0; gbc.gridwidth = 2; panel.add(urlField, gbc);
////
////        // Class Name
////        JLabel classLabel = new JLabel("Class Name:");
////        JTextField classField = new JTextField();
////        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1; panel.add(classLabel, gbc);
////        gbc.gridx = 1; gbc.gridy = 1; gbc.gridwidth = 2; panel.add(classField, gbc);
////
////        // Package dropdown
////        JLabel packageLabel = new JLabel("Package:");
////        String[] packages = {"pages", "com.amazone.pages", "com.example.pages"};
////        JComboBox<String> packageDropdown = new JComboBox<>(packages);
////        packageDropdown.setEditable(true); // allow custom package
////        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1; panel.add(packageLabel, gbc);
////        gbc.gridx = 1; gbc.gridy = 2; gbc.gridwidth = 2; panel.add(packageDropdown, gbc);
////
////        // Folder chooser
////        JLabel folderLabel = new JLabel("Save Folder:");
////        JTextField folderField = new JTextField();
////        JButton browseBtn = new JButton("Browse...");
////        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 1; panel.add(folderLabel, gbc);
////        gbc.gridx = 1; gbc.gridy = 3; panel.add(folderField, gbc);
////        gbc.gridx = 2; gbc.gridy = 3; panel.add(browseBtn, gbc);
////
////        browseBtn.addActionListener(e -> {
////            JFileChooser chooser = new JFileChooser();
////            chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
////            int option = chooser.showOpenDialog(frame);
////            if (option == JFileChooser.APPROVE_OPTION) {
////                File selectedFolder = chooser.getSelectedFile();
////                folderField.setText(selectedFolder.getAbsolutePath());
////            }
////        });
////
////        // Generate button
////        JButton generateBtn = new JButton("Generate POM");
////        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 3; panel.add(generateBtn, gbc);
////
////        frame.add(panel);
////        frame.setVisible(true);
////
////        // Button action
////        generateBtn.addActionListener(e -> {
////            String url = urlField.getText().trim();
////            String className = classField.getText().trim();
////            String packageName = packageDropdown.getSelectedItem().toString().trim();
////            String folderPath = folderField.getText().trim();
////
////            if (url.isEmpty() || className.isEmpty() || packageName.isEmpty() || folderPath.isEmpty()) {
////                JOptionPane.showMessageDialog(frame, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
////                return;
////            }
////
////            new Thread(() -> {
////                try {
////                    SeleniumPOMBuilder.generatePOM(url, className, packageName, folderPath);
////                    JOptionPane.showMessageDialog(frame, "POM class generated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
////                } catch (Exception ex) {
////                    ex.printStackTrace();
////                    JOptionPane.showMessageDialog(frame, "Error generating POM:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
////                }
////            }).start();
////        });
////    }
////}
////
////
////
////
////
////
////
////
////
//
//
////package utilities;
////
////import javax.swing.*;
////import java.awt.*;
////import java.awt.event.ActionEvent;
////import java.awt.event.ActionListener;
////
////public class POMBuilderUI {
////
////    public static void main(String[] args) {
////        SwingUtilities.invokeLater(POMBuilderUI::createAndShowGUI);
////    }
////
////    private static void createAndShowGUI() {
////        // Frame
////        JFrame frame = new JFrame("Selenium POM Builder");
////        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
////        frame.setSize(400, 250);
////        frame.setLocationRelativeTo(null); // center
////        frame.setResizable(false);
////
////        // Panel
////        JPanel panel = new JPanel();
////        panel.setLayout(new GridLayout(5, 2, 10, 10));
////        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
////
////        // Labels and text fields
////        JLabel urlLabel = new JLabel("Page URL:");
////        JTextField urlField = new JTextField();
////
////        JLabel classLabel = new JLabel("Class Name:");
////        JTextField classField = new JTextField();
////
////        JLabel packageLabel = new JLabel("Package Name:");
////        JTextField packageField = new JTextField("pages");
////
////        JLabel folderLabel = new JLabel("Save Folder Path:");
////        JTextField folderField = new JTextField("C:/Users/admin/OneDrive/Desktop/Project_WorkSpace/Amazon/src/test/java/com/amazone/pages");
////
////        JButton generateBtn = new JButton("Generate POM");
////
////        panel.add(urlLabel);
////        panel.add(urlField);
////        panel.add(classLabel);
////        panel.add(classField);
////        panel.add(packageLabel);
////        panel.add(packageField);
////        panel.add(folderLabel);
////        panel.add(folderField);
////        panel.add(new JLabel()); // empty
////        panel.add(generateBtn);
////
////        frame.getContentPane().add(panel);
////        frame.setVisible(true);
////
////        // Button action
////        generateBtn.addActionListener(new ActionListener() {
////            @Override
////            public void actionPerformed(ActionEvent e) {
////                String url = urlField.getText().trim();
////                String className = classField.getText().trim();
////                String packageName = packageField.getText().trim();
////                String folderPath = folderField.getText().trim();
////
////                if (url.isEmpty() || className.isEmpty() || packageName.isEmpty() || folderPath.isEmpty()) {
////                    JOptionPane.showMessageDialog(frame, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
////                    return;
////                }
////
////                // Run POM generation in a separate thread
////                new Thread(() -> {
////                    try {
////                        SeleniumPOMBuilder.generatePOM(url, className, packageName, folderPath);
////                        JOptionPane.showMessageDialog(frame, "POM class generated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
////                    } catch (Exception ex) {
////                        ex.printStackTrace();
////                        JOptionPane.showMessageDialog(frame, "Error generating POM:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
////                    }
////                }).start();
////            }
////        });
////    }
////}
