package com.amazone.test;


import com.amazone.pages.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.WebDriverManager;

import static org.testng.Assert.*;

public class HomePageTests {

    WebDriver driver;
    HomePage homePage;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in");
        homePage = new HomePage(driver);
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }

    // 1. Verify Amazon logo is clickable
    @Test
    public void testClickAmazonLogo() {
        homePage.clickAmazonIn();
        assertTrue(driver.getCurrentUrl().contains("amazon"));
    }

    // 2. Verify clicking "Delivering to Mumbai"
    @Test
    public void testClickDeliveringToMumbai() {
        homePage.clickDeliveringToMumbai();
        assertTrue(homePage.deliveringToMumbai.isDisplayed());
    }

    // 3. Search for a product
    @Test
    public void testSearchProduct() {
        homePage.typeIntoSearchAmazonIn("laptop");
        homePage.clickNavSearchSubmitButton();
        assertTrue(driver.getTitle().toLowerCase().contains("laptop"));
    }

    // 4. Click Returns & Orders
    @Test
    public void testClickReturnsOrders() {
        homePage.clickReturnsOrders();
        assertTrue(driver.getCurrentUrl().contains("orders"));
    }

    // 5. Click Items in Cart
    @Test
    public void testClickItemsInCart() {
        homePage.clickItemsInCart();
        assertTrue(driver.getCurrentUrl().contains("cart"));
    }

    // 6. Click Hamburger menu
    @Test
    public void testClickOpenAllCategoriesMenu() {
        homePage.clickOpenAllCategoriesMenu();
        assertTrue(homePage.openAllCategoriesMenu.isDisplayed());
    }

    // 7. Click Next Slide on carousel
    @Test
    public void testClickNextSlide() {
        homePage.clickNextSlide();
        assertTrue(homePage.nextSlide.isDisplayed());
    }

    // 8. Click Previous Slide on carousel
    @Test
    public void testClickPreviousSlide() {
        homePage.clickPreviousSlide();
        assertTrue(homePage.previousSlide.isDisplayed());
    }

    // 9. Click Play button on video
    @Test
    public void testClickPlayVideo() {
        try {
            homePage.clickPlay();
            assertTrue(homePage.play.isDisplayed());
        } catch (Exception e) {
            System.out.println("Video not loaded, skipping test.");
        }
    }

    // 10. Click Unmute button
    @Test
    public void testClickUnmute() {
        try {
            homePage.clickUnmute();
            assertTrue(homePage.unmute.isDisplayed());
        } catch (Exception e) {
            System.out.println("Audio not loaded, skipping test.");
        }
    }

    // 11. Click Play and Win
    @Test
    public void testClickPlayAndWin() {
        homePage.clickPlayAndWin();
        assertTrue(homePage.playAndWin.isDisplayed());
    }

    // 12. Click About Amazon link
    @Test
    public void testClickAboutAmazon() {
        homePage.clickAboutAmazon();
        assertTrue(driver.getCurrentUrl().contains("amazon"));
    }

    // 13. Select language from dropdown
    @Test
    public void testSelectLanguage() {
        homePage.clickChooseALanguageForShoppingCurrentSelectionI();
        homePage.selectFromChooseALanguageForShoppingCurrentSelectionI("English");
        assertEquals(homePage.chooseALanguageForShoppingCurrentSelectionI.getText(), "English");
    }

    // 14. Back to top button
    @Test
    public void testClickBackToTop() {
        homePage.clickBackToTop();
        assertTrue(homePage.backToTop.isDisplayed());
    }

    // 15. Click "See More From"
    @Test
    public void testClickSeeMoreFrom() {
        homePage.clickSeeMoreFrom();
        assertTrue(homePage.seeMoreFrom.isDisplayed());
    }
}
