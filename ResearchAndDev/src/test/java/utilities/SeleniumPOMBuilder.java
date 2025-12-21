
package utilities;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;

public class SeleniumPOMBuilder {

    public static void generatePOM(String url, String className, String packageName, String saveFolder) throws Exception {
        Objects.requireNonNull(url);
        Objects.requireNonNull(className);
        Objects.requireNonNull(packageName);
        Objects.requireNonNull(saveFolder);

        WebDriverManager.chromedriver().setup();
  
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
            driver.get(url);

            Thread.sleep(3000);

            String cssQuery = String.join(",",
                    "input",
                    "button",
                    "a",
                    "select",
                    "textarea",
                    "img[onclick]",
                    "[onclick]",
                    "[role=button]",
                    "[tabindex]",
                    "[data-testid]",
                    "label"
            );

            List<WebElement> rawElements = driver.findElements(By.cssSelector(cssQuery));

            List<WebElement> extra = driver.findElements(By.cssSelector("span[onclick], svg[role='img'], svg[onclick]"));
            rawElements.addAll(extra);

            List<WebElement> elements = filterAndDeduplicate(driver, rawElements);

            LinkedHashMap<String, Locator> locators = new LinkedHashMap<>();
            Set<String> usedNames = new HashSet<>();

            int autoCounter = 1;
            for (WebElement el : elements) {
                try {
                    if (!isElementVisible(driver, el)) continue;
                    if (!isElementInteractable(el)) continue;

                    // Determine locator according to priority
                    String id = safeGetAttr(el, "id");
                    String nameAttr = safeGetAttr(el, "name");
                    String cssLocator = getShortCss(el);
                    String xpathFallback = computeShortXPath(driver, el);

                    Locator chosen;
                    if (!id.isEmpty()) {
                        chosen = new Locator("id", id);
                    } else if (!nameAttr.isEmpty()) {
                        chosen = new Locator("name", nameAttr);
                    } else if (!cssLocator.isEmpty()) {
                        chosen = new Locator("css", cssLocator);
                    } else if (!xpathFallback.isEmpty()) {
                        chosen = new Locator("xpath", xpathFallback);
                    } else {
                        continue;
                    }

                    String rawName = pickBestName(el, id, nameAttr);
                    if (rawName.isEmpty()) rawName = "element" + (autoCounter++);
                    String varName = toCamelCase(cleanString(rawName));

                    String unique = varName;
                    int suf = 1;
                    while (usedNames.contains(unique) || unique.isEmpty()) {
                        unique = varName + suf++;
                    }
                    usedNames.add(unique);

                   
                    if (locators.values().stream().anyMatch(l -> l.equals(chosen))) continue;

                    locators.put(unique, chosen);

                } catch (StaleElementReferenceException sere) {
                    // element vanished; skip
                } catch (Exception ex) {
                    // skip problematic element
                }
            }

           
            String javaSource = buildClass(packageName, className, locators);

           
            File folder = new File(saveFolder);
            if (!folder.exists()) folder.mkdirs();
            File file = new File(folder, className + ".java");
            try (FileWriter fw = new FileWriter(file)) {
                fw.write(javaSource);
            }

            System.out.println("Generated POM: " + file.getAbsolutePath());
        } finally {
            driver.quit();
        }
    }

    // integration automation helper here

    private static List<WebElement> filterAndDeduplicate(WebDriver driver, List<WebElement> raw) {
        List<WebElement> out = new ArrayList<>();
        Set<String> seen = new HashSet<>();

        for (WebElement e : raw) {
            try {
                if (e == null) continue;
                // get a short identity string for the element via JS (tag + id + classes + nth-child path)
                String sig = (String) ((JavascriptExecutor) driver).executeScript(
                        "function sig(el){ if(!el) return ''; " +
                                "var s=el.tagName.toLowerCase();" +
                                "if(el.id) s += '#'+el.id; " +
                                "if(el.className) s += '.'+el.className.toString().replace(/\\s+/g,'.');" +
                                "return s + '|' + (el.outerHTML? el.outerHTML.length : 0) + '|' + (el.getAttribute('data-testid')||''); } return sig(arguments[0]);",
                        e);
                if (sig == null) sig = UUID.randomUUID().toString();
                if (seen.contains(sig)) continue;
                seen.add(sig);
                out.add(e);
            } catch (StaleElementReferenceException ignored) {
            } catch (WebDriverException ignored) {
            }
        }
        return out;
    }

    private static boolean isElementVisible(WebDriver driver, WebElement el) {
        try {
            if (!el.isDisplayed()) return false;
            String vis = (String) ((JavascriptExecutor) driver).executeScript(
                    "var s = window.getComputedStyle(arguments[0]); return s && s.getPropertyValue('visibility') || '';",
                    el);
            if (vis != null && (vis.contains("hidden") || vis.contains("collapse"))) return false;
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    private static boolean isElementInteractable(WebElement el) {
        try {
            if (!el.isEnabled()) return false;
        } catch (Exception ignored) {}
        // accept inputs, buttons, links, selects, textareas and elements having onclick or role=button/tabindex
        try {
            String tag = el.getTagName().toLowerCase();
            if (Arrays.asList("input", "button", "a", "select", "textarea").contains(tag)) return true;
            String onclick = safeGetAttr(el, "onclick");
            String role = safeGetAttr(el, "role");
            String tabindex = safeGetAttr(el, "tabindex");
            if (!onclick.isEmpty() || "button".equalsIgnoreCase(role) || (tabindex != null && !tabindex.isEmpty()))
                return true;
        } catch (Exception ex) {
            return false;
        }
        return false;
    }

    private static String safeGetAttr(WebElement el, String name) {
        try {
            String v = el.getAttribute(name);
            return v == null ? "" : v.trim();
        } catch (Exception ex) {
            return "";
        }
    }

 
    private static String getShortCss(WebElement el) {
        try {
            String classes = safeGetAttr(el, "class");
            String tag = el.getTagName().toLowerCase();
            if (classes.isEmpty()) return "";
            String first = Arrays.stream(classes.split("\\s+"))
                    .filter(s -> !s.trim().isEmpty())
                    .findFirst().orElse("");
            if (first.length() > 0 && first.length() < 40 && !first.matches("\\d+")) {
                // sanitize class name
                first = first.replaceAll("[^a-zA-Z0-9_-]", "");
                if (first.isEmpty()) return "";
                return tag + "." + first;
            }
            return "";
        } catch (Exception ex) {
            return "";
        }
    }

   
    private static String computeShortXPath(WebDriver driver, WebElement el) {
        try {
            Object res = ((JavascriptExecutor) driver).executeScript(
                    "function getXPath(el){ if(!el) return ''; " +
                            "if(el.id) return \"//*[@id='\"+el.id+\"']\"; " +
                            "var segs=[]; for(; el && el.nodeType==1; el=el.parentNode){ " +
                            "var idx=1; var sib=el.previousSibling; for(; sib; sib=sib.previousSibling){ if(sib.nodeType===1 && sib.nodeName===el.nodeName) idx++; } " +
                            "var name = el.nodeName.toLowerCase(); segs.unshift(name + (idx>1?\"[\"+idx+\"]\":\"\")); if(el.parentNode && el.parentNode.id) { segs.unshift(\"*[@id='\"+el.parentNode.id+\"']\"); break; } } " +
                            "var s = segs.join('/'); if(s.indexOf('*[@id=')===0) return '//' + s; return '/' + s;} return getXPath(arguments[0]);",
                    el);
            if (res == null) return "";
            String xpath = res.toString();
            // truncate extremely long XPaths to last 6 segments
            String[] parts = xpath.split("/");
            if (parts.length > 8) {
                String truncated = String.join("/", Arrays.copyOfRange(parts, parts.length - 7, parts.length));
                if (!truncated.startsWith("/")) truncated = "/" + truncated;
                return truncated;
            }
            return xpath;
        } catch (Exception ex) {
            return "";
        }
    }

    private static String pickBestName(WebElement el, String id, String nameAttr) {
        String aria = safeGetAttr(el, "aria-label");
        if (!aria.isEmpty()) return aria;
        String alt = safeGetAttr(el, "alt");
        if (!alt.isEmpty()) return alt;
        String placeholder = safeGetAttr(el, "placeholder");
        if (!placeholder.isEmpty()) return placeholder;
        String title = safeGetAttr(el, "title");
        if (!title.isEmpty()) return title;
        String text = "";
        try { text = el.getText(); } catch (Exception ignored) { }
        if (text != null && !text.trim().isEmpty()) {
            // use just first 3 words for name
            String[] w = text.trim().split("\\s+");
            return String.join(" ", Arrays.copyOfRange(w, 0, Math.min(3, w.length)));
        }
        if (!id.isEmpty()) return id;
        if (!nameAttr.isEmpty()) return nameAttr;
        // fallback to tag + unique index
        try {
            return el.getTagName();
        } catch (Exception ex) {
            return "element";
        }
    }

    private static String cleanString(String raw) {
        if (raw == null) return "";
        // remove non-alphanum, collapse spaces, trim
        String s = raw.replaceAll("[^a-zA-Z0-9 ]", " ").replaceAll("\\s+", " ").trim();
        if (s.length() > 50) s = s.substring(0, 50);
        return s;
    }

    private static String toCamelCase(String s) {
        if (s == null || s.isEmpty()) return "";
        String[] parts = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            String p = parts[i].trim();
            if (p.isEmpty()) continue;
            p = p.replaceAll("^[0-9]+", ""); // remove leading digits
            if (p.isEmpty()) continue;
            if (i == 0) sb.append(p.substring(0, 1).toLowerCase()).append(p.substring(1));
            else sb.append(p.substring(0, 1).toUpperCase()).append(p.substring(1));
        }
        
        String name = sb.toString();
        if (name.isEmpty() || !Character.isJavaIdentifierStart(name.charAt(0))) name = "elem" + name;
        name = name.replaceAll("[^a-zA-Z0-9]", "");
        return name;
    }

    
    private static String buildClass(String packageName, String className, LinkedHashMap<String, Locator> locators) {
        StringBuilder sb = new StringBuilder();

        sb.append("package ").append(packageName).append(";\n\n");
        sb.append("import org.openqa.selenium.WebDriver;\n");
        sb.append("import org.openqa.selenium.WebElement;\n");
        sb.append("import org.openqa.selenium.support.FindBy;\n");
        sb.append("import org.openqa.selenium.support.PageFactory;\n");
        sb.append("import org.openqa.selenium.support.ui.Select;\n");
        sb.append("import org.openqa.selenium.support.ui.ExpectedConditions;\n");
        sb.append("import org.openqa.selenium.support.ui.WebDriverWait;\n");
        sb.append("import java.time.Duration;\n\n");

        sb.append("public class ").append(className).append(" {\n\n");
        sb.append("    WebDriver driver;\n");
        sb.append("    WebDriverWait wait;\n\n");
        sb.append("    public ").append(className).append("(WebDriver driver) {\n");
        sb.append("        this.driver = driver;\n");
        sb.append("        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));\n");
        sb.append("        PageFactory.initElements(driver, this);\n");
        sb.append("    }\n\n");

        
        for (Map.Entry<String, Locator> e : locators.entrySet()) {
            String name = e.getKey();
            Locator l = e.getValue();
            switch (l.type) {
                case "id":
                    sb.append("    @FindBy(id = \"").append(escapeForJava(l.value)).append("\")\n");
                    break;
                case "name":
                    sb.append("    @FindBy(name = \"").append(escapeForJava(l.value)).append("\")\n");
                    break;
                case "css":
                    sb.append("    @FindBy(css = \"").append(escapeForJava(l.value)).append("\")\n");
                    break;
                case "xpath":
                    sb.append("    @FindBy(xpath = \"").append(escapeForJava(l.value)).append("\")\n");
                    break;
                default:
                    sb.append("    // unsupported locator\n");
            }
            sb.append("    public WebElement ").append(name).append(";\n\n");
        }

     
        for (Map.Entry<String, Locator> e : locators.entrySet()) {
            String name = e.getKey();
            Locator l = e.getValue();
        
            sb.append("    public void click").append(capitalize(name)).append("() {\n");
            sb.append("        wait.until(ExpectedConditions.elementToBeClickable(").append(name).append(")).click();\n");
            sb.append("    }\n\n");

           
            if (name.toLowerCase().matches(".*(search|input|text|email|name|phone|query|pwd|password).*")) {
                sb.append("    public void typeInto").append(capitalize(name)).append("(String text) {\n");
                sb.append("        wait.until(ExpectedConditions.visibilityOf(").append(name).append(")).clear();\n");
                sb.append("        ").append(name).append(".sendKeys(text);\n");
                sb.append("    }\n\n");
            }

            
            if (name.toLowerCase().matches(".*(select|country|state|month|year|day|size).*")) {
                sb.append("    public void selectFrom").append(capitalize(name)).append("(String value) {\n");
                sb.append("        new Select(").append(name).append(").selectByVisibleText(value);\n");
                sb.append("    }\n\n");
            }
        }

        sb.append("}\n");
        return sb.toString();
    }

    private static String escapeForJava(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private static String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }

    // simple holder for locator
    private static class Locator {
        String type; // id, name, css, xpath
        String value;

        Locator(String type, String value) {
            this.type = type;
            this.value = value;
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Locator)) return false;
            Locator other = (Locator) o;
            return Objects.equals(type, other.type) && Objects.equals(value, other.value);
        }

        @Override
        public int hashCode() {
            return Objects.hash(type, value);
        }

        @Override
        public String toString() {
            return type + ":" + value;
        }
    }

    // checking purpose ony
    public static void main(String[] args) throws Exception {
        // Example usage:
        String url = "https://www.amazon.in/";
        String className = "HomePage";
        String packageName = "com.amazone.pages";
        String saveFolder = "C:/Users/admin/OneDrive/Desktop/Project_WorkSpace/Amazon/src/test/java/com/amazone/pages";
        generatePOM(url, className, packageName, saveFolder);
    }
}










//package utilities;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.Select;
//
//import java.io.File;
//import java.io.FileWriter;
//import java.io.IOException;
//import java.util.HashSet;
//import java.util.List;
//import java.util.Set;
//
//public class SeleniumPOMBuilder {
//
//    /**
//     * Generate a POM class for the given URL, class name, package, and save folder.
//     *
//     * @param url         URL of the web page
//     * @param className   Name of the POM class to generate
//     * @param packageName Package name of the POM class
//     * @param saveFolder  Absolute path to save the generated POM
//     */
//    public static void generatePOM(String url, String className, String packageName, String saveFolder)
//            throws InterruptedException, IOException {
//
//        // Setup Selenium Chrome
//        WebDriverManager.chromedriver().setup();
//        WebDriver driver = new ChromeDriver();
//        driver.get(url);
//
//        // Wait for JS rendering (replace with explicit waits if needed)
//        Thread.sleep(3000);
//
//        // Find all interactive elements
//        List<WebElement> elements = driver.findElements(By.cssSelector("input, button, select, textarea, a"));
//
//        StringBuilder pom = new StringBuilder();
//        pom.append("package ").append(packageName).append(";\n\n");
//        pom.append("import org.openqa.selenium.WebDriver;\n");
//        pom.append("import org.openqa.selenium.WebElement;\n");
//        pom.append("import org.openqa.selenium.support.FindBy;\n");
//        pom.append("import org.openqa.selenium.support.PageFactory;\n");
//        pom.append("import org.openqa.selenium.support.ui.Select;\n\n");
//
//        pom.append("public class ").append(className).append(" {\n\n");
//        pom.append("    WebDriver driver;\n\n");
//        pom.append("    public ").append(className).append("(WebDriver driver) {\n");
//        pom.append("        this.driver = driver;\n");
//        pom.append("        PageFactory.initElements(driver, this);\n");
//        pom.append("    }\n\n");
//
//        // Track duplicate locators
//        Set<String> addedLocators = new HashSet<>();
//        int counter = 1;
//
//        for (WebElement el : elements) {
//            try {
//                if (!el.isDisplayed()) continue; // skip hidden elements
//
//                String locator;
//                String id = getAttrSafe(el, "id");
//                String nameAttr = getAttrSafe(el, "name");
//
//                if (!id.isEmpty()) locator = "@FindBy(id=\"" + id + "\")";
//                else if (!nameAttr.isEmpty()) locator = "@FindBy(name=\"" + nameAttr + "\")";
//                else locator = "@FindBy(xpath=\"" + getElementXPath(driver, el) + "\")";
//
//                // Skip duplicates
//                if (addedLocators.contains(locator)) continue;
//                addedLocators.add(locator);
//
//                String varName = getElementName(el, counter++);
//
//                pom.append("    ").append(locator).append("\n");
//                pom.append("    public WebElement ").append(varName).append(";\n\n");
//
//                // Generate methods
//                String tag = el.getTagName();
//                if (tag.equalsIgnoreCase("input") || tag.equalsIgnoreCase("textarea")) {
//                    pom.append("    public void typeInto").append(capitalize(varName))
//                            .append("(String text) {\n")
//                            .append("        ").append(varName).append(".sendKeys(text);\n")
//                            .append("    }\n\n");
//                } else if (tag.equalsIgnoreCase("button") || tag.equalsIgnoreCase("a")) {
//                    pom.append("    public void click").append(capitalize(varName))
//                            .append("() {\n")
//                            .append("        ").append(varName).append(".click();\n")
//                            .append("    }\n\n");
//                } else if (tag.equalsIgnoreCase("select")) {
//                    pom.append("    public void selectFrom").append(capitalize(varName))
//                            .append("(String value) {\n")
//                            .append("        new Select(").append(varName).append(").selectByVisibleText(value);\n")
//                            .append("    }\n\n");
//                }
//
//            } catch (Exception ignored) {
//                // skip elements that throw errors
//            }
//        }
//
//        pom.append("}\n");
//
//        // Save file to the specified folder
//        File folder = new File(saveFolder);
//        if (!folder.exists()) folder.mkdirs();
//        File file = new File(folder, className + ".java");
//        FileWriter writer = new FileWriter(file);
//        writer.write(pom.toString());
//        writer.close();
//
//        driver.quit();
//        System.out.println("POM class " + className + ".java generated successfully in " + saveFolder);
//    }
//
//    // ---------------- Helper Methods ----------------
//
//    private static String getElementName(WebElement el, int counter) {
//        String name = "";
//        String id = getAttrSafe(el, "id");
//        String nameAttr = getAttrSafe(el, "name");
//        String placeholder = getAttrSafe(el, "placeholder");
//        String aria = getAttrSafe(el, "aria-label");
//        String text = (el.getText() != null) ? el.getText() : "";
//
//        if (!id.isEmpty()) name = id;
//        else if (!nameAttr.isEmpty()) name = nameAttr;
//        else if (!placeholder.isEmpty()) name = placeholder;
//        else if (!aria.isEmpty()) name = aria;
//        else if (!text.isEmpty()) name = text;
//        else name = "element" + counter;
//
//        // Clean and convert to camelCase
//        name = name.replaceAll("[^a-zA-Z0-9]", " ");
//        String[] parts = name.split(" ");
//        StringBuilder sb = new StringBuilder();
//        for (int i = 0; i < parts.length; i++) {
//            String part = parts[i];
//            if (part.isEmpty()) continue;
//            if (i == 0) sb.append(part.substring(0, 1).toLowerCase()).append(part.substring(1));
//            else sb.append(capitalize(part));
//        }
//        return sb.toString();
//    }
//
//    private static String getAttrSafe(WebElement el, String attr) {
//        String val = el.getAttribute(attr);
//        return (val != null) ? val : "";
//    }
//
//    private static String capitalize(String str) {
//        return str.substring(0, 1).toUpperCase() + str.substring(1);
//    }
//
//    private static String getElementXPath(WebDriver driver, WebElement element) {
//        return (String) ((org.openqa.selenium.JavascriptExecutor) driver)
//                .executeScript(
//                        "function absoluteXPath(element) {" +
//                                "var comp, comps = [];" +
//                                "var parent = null;" +
//                                "var xpath = '';" +
//                                "var getPos = function(element) { var position = 1, curNode;" +
//                                "if (element.nodeType == Node.ATTRIBUTE_NODE) return null;" +
//                                "for (curNode = element.previousSibling; curNode; curNode = curNode.previousSibling) {" +
//                                "if (curNode.nodeName == element.nodeName) ++position;} return position;};" +
//                                "if (element instanceof Document) return '/';" +
//                                "for (; element && !(element instanceof Document); element = element.nodeType ==Node.ATTRIBUTE_NODE ? element.ownerElement : element.parentNode) {" +
//                                "comp = comps[comps.length] = {};" +
//                                "switch (element.nodeType) { case Node.TEXT_NODE: comp.name = 'text()'; break;" +
//                                "case Node.ATTRIBUTE_NODE: comp.name = '@' + element.nodeName; break;" +
//                                "case Node.ELEMENT_NODE: comp.name = element.nodeName; break;} comp.position = getPos(element);}" +
//                                "for (var i = comps.length - 1; i >= 0; i--) { comp = comps[i]; xpath += '/' + comp.name.toLowerCase();" +
//                                "if (comp.position !== null && comp.position > 1) xpath += '[' + comp.position + ']';}" +
//                                "return xpath;} return absoluteXPath(arguments[0]);", element);
//    }
//
//    // Optional main for testing
//    public static void main(String[] args) throws Exception {
//        String url = "https://www.amazon.in/";
//        String className = "HomePage";
//        String packageName = "com.amazone.pages";
//        String folderPath = "C:/Users/admin/OneDrive/Desktop/Project_WorkSpace/Amazon/src/test/java/com/amazone/pages";
//
//        generatePOM(url, className, packageName, folderPath);
//    }
//}
//







//package utilities;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.Select;
//
//import java.io.File;
//import java.io.FileWriter;
//import java.io.IOException;
//import java.util.List;
//
//public class SeleniumPOMBuilder {
//
//    public static void generatePOM(String url, String className) throws InterruptedException, IOException {
//        // Setup Selenium Chrome
//        WebDriverManager.chromedriver().setup();
//        WebDriver driver = new ChromeDriver();
//        driver.get(url);
//
//        // Wait for JS rendering (replace with explicit waits if needed)
//        Thread.sleep(3000);
//
//        // Find all interactive elements
//        List<WebElement> elements = driver.findElements(By.cssSelector("input, button, select, textarea, a"));
//
//        StringBuilder pom = new StringBuilder();
//        pom.append("package pages;\n\n");
//        pom.append("import org.openqa.selenium.WebDriver;\n");
//        pom.append("import org.openqa.selenium.WebElement;\n");
//        pom.append("import org.openqa.selenium.support.FindBy;\n");
//        pom.append("import org.openqa.selenium.support.PageFactory;\n");
//        pom.append("import org.openqa.selenium.support.ui.Select;\n\n");
//
//        pom.append("public class ").append(className).append(" {\n\n");
//        pom.append("    WebDriver driver;\n\n");
//        pom.append("    public ").append(className).append("(WebDriver driver) {\n");
//        pom.append("        this.driver = driver;\n");
//        pom.append("        PageFactory.initElements(driver, this);\n");
//        pom.append("    }\n\n");
//
//        int counter = 1;
//        for (WebElement el : elements) {
//            String varName = getElementName(el, counter++);
//
//            String locator;
//            String id = getAttrSafe(el, "id");
//            String nameAttr = getAttrSafe(el, "name");
//
//            if (!id.isEmpty()) {
//                locator = "@FindBy(id=\"" + id + "\")";
//            } else if (!nameAttr.isEmpty()) {
//                locator = "@FindBy(name=\"" + nameAttr + "\")";
//            } else {
//                locator = "@FindBy(xpath=\"" + getElementXPath(driver, el) + "\")";
//            }
//
//            // Add WebElement
//            pom.append("    ").append(locator).append("\n");
//            pom.append("    public WebElement ").append(varName).append(";\n\n");
//
//            // Generate basic methods
//            String tag = el.getTagName();
//            if (tag.equalsIgnoreCase("input") || tag.equalsIgnoreCase("textarea")) {
//                pom.append("    public void typeInto").append(capitalize(varName))
//                        .append("(String text) {\n")
//                        .append("        ").append(varName).append(".sendKeys(text);\n")
//                        .append("    }\n\n");
//            } else if (tag.equalsIgnoreCase("button") || tag.equalsIgnoreCase("a")) {
//                pom.append("    public void click").append(capitalize(varName))
//                        .append("() {\n")
//                        .append("        ").append(varName).append(".click();\n")
//                        .append("    }\n\n");
//            } else if (tag.equalsIgnoreCase("select")) {
//                pom.append("    public void selectFrom").append(capitalize(varName))
//                        .append("(String value) {\n")
//                        .append("        new Select(").append(varName).append(").selectByVisibleText(value);\n")
//                        .append("    }\n\n");
//            }
//        }
//
//        pom.append("}\n");
//
//        // Save file to target project folder
//        String folderPath = "C:/Users/admin/OneDrive/Desktop/Project_WorkSpace/Amazon/src/test/java/com/amazone/pages";
//        File folder = new File(folderPath);
//        if (!folder.exists()) {
//            folder.mkdirs(); // create folder if not exists
//        }
//
//        File file = new File(folder, className + ".java");
//        FileWriter writer = new FileWriter(file);
//        writer.write(pom.toString());
//        writer.close();
//
//        driver.quit(); // close browser
//        System.out.println("POM class " + className + ".java generated successfully in " + folderPath);
//    }
//
//    // Generate meaningful WebElement names safely
//    private static String getElementName(WebElement el, int counter) {
//        String name = "";
//
//        String id = getAttrSafe(el, "id");
//        String nameAttr = getAttrSafe(el, "name");
//        String placeholder = getAttrSafe(el, "placeholder");
//        String aria = getAttrSafe(el, "aria-label");
//        String text = (el.getText() != null) ? el.getText() : "";
//
//        if (!id.isEmpty()) {
//            name = id;
//        } else if (!nameAttr.isEmpty()) {
//            name = nameAttr;
//        } else if (!placeholder.isEmpty()) {
//            name = placeholder;
//        } else if (!aria.isEmpty()) {
//            name = aria;
//        } else if (!text.isEmpty()) {
//            name = text;
//        } else {
//            name = "element" + counter;
//        }
//
//        // Clean name: remove special chars & spaces, camelCase
//        name = name.replaceAll("[^a-zA-Z0-9]", " ");
//        String[] parts = name.split(" ");
//        StringBuilder sb = new StringBuilder();
//        for (int i = 0; i < parts.length; i++) {
//            String part = parts[i];
//            if (part.isEmpty()) continue;
//            if (i == 0) sb.append(part.substring(0, 1).toLowerCase()).append(part.substring(1));
//            else sb.append(capitalize(part));
//        }
//        return sb.toString();
//    }
//
//    // Safe attribute getter
//    private static String getAttrSafe(WebElement el, String attr) {
//        String val = el.getAttribute(attr);
//        return (val != null) ? val : "";
//    }
//
//    // Capitalize first letter
//    private static String capitalize(String str) {
//        return str.substring(0, 1).toUpperCase() + str.substring(1);
//    }
//
//    // Helper: get XPath of element
//    private static String getElementXPath(WebDriver driver, WebElement element) {
//        return (String) ((org.openqa.selenium.JavascriptExecutor) driver)
//                .executeScript(
//                        "function absoluteXPath(element) {" +
//                                "var comp, comps = [];" +
//                                "var parent = null;" +
//                                "var xpath = '';" +
//                                "var getPos = function(element) {" +
//                                "var position = 1, curNode;" +
//                                "if (element.nodeType == Node.ATTRIBUTE_NODE) { return null; }" +
//                                "for (curNode = element.previousSibling; curNode; curNode = curNode.previousSibling) {" +
//                                "if (curNode.nodeName == element.nodeName) { ++position; } } return position; };" +
//
//                                "if (element instanceof Document) { return '/'; }" +
//
//                                "for (; element && !(element instanceof Document); element = element.nodeType ==Node.ATTRIBUTE_NODE ? element.ownerElement : element.parentNode) {" +
//                                "comp = comps[comps.length] = {};" +
//                                "switch (element.nodeType) { case Node.TEXT_NODE: comp.name = 'text()'; break;" +
//                                "case Node.ATTRIBUTE_NODE: comp.name = '@' + element.nodeName; break;" +
//                                "case Node.ELEMENT_NODE: comp.name = element.nodeName; break; }" +
//                                "comp.position = getPos(element); }" +
//
//                                "for (var i = comps.length - 1; i >= 0; i--) {" +
//                                "comp = comps[i]; xpath += '/' + comp.name.toLowerCase();" +
//                                "if (comp.position !== null && comp.position > 1) { xpath += '[' + comp.position + ']'; } }" +
//
//                                "return xpath; } return absoluteXPath(arguments[0]);", element);
//    }
//
//    public static void main(String[] args) throws Exception {
//        generatePOM("https://www.amazon.in/", "HomePage");
//    }
//}
//
//
//
//
////package utilities;
////
////import io.github.bonigarcia.wdm.WebDriverManager;
////import org.openqa.selenium.By;
////import org.openqa.selenium.WebDriver;
////import org.openqa.selenium.WebElement;
////import org.openqa.selenium.chrome.ChromeDriver;
////
////import java.io.File;
////import java.io.FileWriter;
////import java.io.IOException;
////import java.util.List;
////
////public class SeleniumPOMBuilder {
////
////    public static void generatePOM(String url, String className) throws InterruptedException, IOException {
////        // Setup Selenium Chrome
////        WebDriverManager.chromedriver().setup();
////        WebDriver driver = new ChromeDriver();
////        driver.get(url);
////
////        // Wait for JS rendering (simple sleep for demo)
////        Thread.sleep(3000);
////
////        // Find all interactive elements
////        List<WebElement> elements = driver.findElements(By.cssSelector("input, button, select, textarea, a"));
////
////        StringBuilder pom = new StringBuilder();
////        pom.append("package pages;\n\n");
////        pom.append("import org.openqa.selenium.WebDriver;\n");
////        pom.append("import org.openqa.selenium.WebElement;\n");
////        pom.append("import org.openqa.selenium.support.FindBy;\n");
////        pom.append("import org.openqa.selenium.support.PageFactory;\n");
////        pom.append("import org.openqa.selenium.support.ui.Select;\n\n");
////
////        pom.append("public class ").append(className).append(" {\n\n");
////        pom.append("    WebDriver driver;\n\n");
////        pom.append("    public ").append(className).append("(WebDriver driver) {\n");
////        pom.append("        this.driver = driver;\n");
////        pom.append("        PageFactory.initElements(driver, this);\n");
////        pom.append("    }\n\n");
////
////        int counter = 1;
////        for (WebElement el : elements) {
////            String varName = "element" + counter++;
////            String locator = "";
////
////            if (!el.getAttribute("id").isEmpty()) {
////                locator = "@FindBy(id=\"" + el.getAttribute("id") + "\")";
////            } else if (!el.getAttribute("name").isEmpty()) {
////                locator = "@FindBy(name=\"" + el.getAttribute("name") + "\")";
////            } else {
////                locator = "@FindBy(xpath=\"" + getElementXPath(driver, el) + "\")";
////            }
////
////            // Add WebElement
////            pom.append("    ").append(locator).append("\n");
////            pom.append("    public WebElement ").append(varName).append(";\n\n");
////
////            // Generate basic methods
////            String tag = el.getTagName();
////            if (tag.equalsIgnoreCase("input") || tag.equalsIgnoreCase("textarea")) {
////                pom.append("    public void typeInto").append(capitalize(varName))
////                        .append("(String text) {\n")
////                        .append("        ").append(varName).append(".sendKeys(text);\n")
////                        .append("    }\n\n");
////            } else if (tag.equalsIgnoreCase("button") || tag.equalsIgnoreCase("a")) {
////                pom.append("    public void click").append(capitalize(varName))
////                        .append("() {\n")
////                        .append("        ").append(varName).append(".click();\n")
////                        .append("    }\n\n");
////            } else if (tag.equalsIgnoreCase("select")) {
////                pom.append("    public void selectFrom").append(capitalize(varName))
////                        .append("(String value) {\n")
////                        .append("        new Select(").append(varName).append(").selectByVisibleText(value);\n")
////                        .append("    }\n\n");
////            }
////        }
////
////        pom.append("}\n");
////
////        // Save file
////     // Folder path where the POM class will be saved
////        String folderPath = "C:/Users/admin/OneDrive/Desktop/Project_WorkSpace/Amazon/src/test/java/com/amazone/pages"; // adjust if needed
////        File folder = new File(folderPath);
////        if (!folder.exists()) {
////            folder.mkdirs(); // create folder if it doesn't exist
////        }
////
////        // Save the POM class into the folder
////        File file = new File(folder, className + ".java");
////        FileWriter writer = new FileWriter(file);
////        writer.write(pom.toString());
////        writer.close();
////
////        driver.quit(); // close browser
////        System.out.println("POM class " + className + ".java generated successfully in " + folderPath);
////
////        System.out.println("POM class " + className + ".java generated successfully!");
////    }
////
////    private static String capitalize(String str) {
////        return str.substring(0, 1).toUpperCase() + str.substring(1);
////    }
////
////    // Helper method to get XPath
////    private static String getElementXPath(WebDriver driver, WebElement element) {
////        return (String) ((org.openqa.selenium.JavascriptExecutor) driver)
////                .executeScript(
////                        "function absoluteXPath(element) {" +
////                                "var comp, comps = [];" +
////                                "var parent = null;" +
////                                "var xpath = '';" +
////                                "var getPos = function(element) {" +
////                                "var position = 1, curNode;" +
////                                "if (element.nodeType == Node.ATTRIBUTE_NODE) {" +
////                                "return null;" +
////                                "}" +
////                                "for (curNode = element.previousSibling; curNode; curNode = curNode.previousSibling) {" +
////                                "if (curNode.nodeName == element.nodeName) {" +
////                                "++position;" +
////                                "}" +
////                                "}" +
////                                "return position;" +
////                                "};" +
////
////                                "if (element instanceof Document) {" +
////                                "return '/';" +
////                                "}" +
////
////                                "for (; element && !(element instanceof Document); element = element.nodeType ==Node.ATTRIBUTE_NODE ? element.ownerElement : element.parentNode) {" +
////                                "comp = comps[comps.length] = {};" +
////                                "switch (element.nodeType) {" +
////                                "case Node.TEXT_NODE:" +
////                                "comp.name = 'text()';" +
////                                "break;" +
////                                "case Node.ATTRIBUTE_NODE:" +
////                                "comp.name = '@' + element.nodeName;" +
////                                "break;" +
////                                "case Node.ELEMENT_NODE:" +
////                                "comp.name = element.nodeName;" +
////                                "break;" +
////                                "}" +
////                                "comp.position = getPos(element);" +
////                                "}" +
////
////                                "for (var i = comps.length - 1; i >= 0; i--) {" +
////                                "comp = comps[i];" +
////                                "xpath += '/' + comp.name.toLowerCase();" +
////                                "if (comp.position !== null && comp.position > 1) {" +
////                                "xpath += '[' + comp.position + ']';" +
////                                "}" +
////                                "}" +
////
////                                "return xpath;" +
////                                "} return absoluteXPath(arguments[0]);", element);
////    }
////
////    public static void main(String[] args) throws Exception {
////        generatePOM("https://www.amazon.in/", "HomePAge");
////    }
////}
////
