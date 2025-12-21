package com.amazone.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "nav-logo-sprites")
    public WebElement amazonIn;

    @FindBy(id = "nav-global-location-popover-link")
    public WebElement deliveringToMumbai;

    @FindBy(id = "twotabsearchtextbox")
    public WebElement searchAmazonIn;

    @FindBy(id = "nav-search-submit-button")
    public WebElement navSearchSubmitButton;

    @FindBy(css = "a.nav-a")
    public WebElement chooseALanguageForShoppingInAmazonIndiaThe;

    @FindBy(css = "button.nav-flyout-button")
    public WebElement expandToChangeLanguageOrCountry;

    @FindBy(id = "nav-orders")
    public WebElement returnsOrders;

    @FindBy(id = "nav-cart")
    public WebElement ItemsInCart;

    @FindBy(id = "nav-hamburger-menu")
    public WebElement openAllCategoriesMenu;

    @FindBy(css = "a.a-carousel-goto-prevpage")
    public WebElement previousSlide;

    @FindBy(css = "a.a-link-normal")
    public WebElement a;

    @FindBy(css = "a.a-carousel-goto-nextpage")
    public WebElement nextSlide;

    @FindBy(css = "a.a-spacing-none")
    public WebElement a11;

    @FindBy(css = "a.link--87_Ra")
    public WebElement seeMoreFrom;

    @FindBy(id = "vjs_video_3")
    public WebElement liveVideoQuickDecorAmpOrganisingIdeasForA;

    @FindBy(css = "div.azliveVjsPoster--1tmfS")
    public WebElement div;

    @FindBy(css = "div.azliveVjsBlurPoster--2STM6")
    public WebElement div1;

    @FindBy(css = "div.azliveVjsClearPoster--_nKFC")
    public WebElement div2;

    @FindBy(css = "div.adsOverlayClick--1eVwk")
    public WebElement watchNow;

    @FindBy(css = "button.watchNow--1KAMD")
    public WebElement tapWatchNowToSeeBroadcastInImmersiveView;

    @FindBy(css = "button.plainButton--38kvm")
    public WebElement unmute;

    @FindBy(css = "button.playButton--wDABG")
    public WebElement play;

    @FindBy(xpath = "/*[@id='live-flagship-root']/div/div[2]/div/div[2]/span[2]/a")
    public WebElement earnsCommissions;

    @FindBy(css = "div.imageAnchor--21TeS")
    public WebElement aLOXECosmeticOrganizerBoxDrawersStoragePlast;

    @FindBy(css = "div.title--3qM6_")
    public WebElement aLOXECosmeticOrganizer;

    @FindBy(id = "dd301605-be92-4ca2-80ea-42a82bc5d072-customTile-formattedTitle")
    public WebElement playAndWin;

    @FindBy(css = "div.link--1-tfr")
    public WebElement playNow;

    @FindBy(id = "422f3358-967d-43a7-9b7f-658a29fdd383-customTile-formattedTitle")
    public WebElement watchMoreLivestreams;

    @FindBy(id = "navBackToTop")
    public WebElement backToTop;

    @FindBy(css = "a.nav_a")
    public WebElement aboutAmazon;

    @FindBy(xpath = "//*[@id='navFooter']/div[3]/span/div/a")
    public WebElement amazonIndiaHome;

    @FindBy(css = "a.icp-language-link")
    public WebElement chooseALanguageForShoppingCurrentSelectionI;

    @FindBy(css = "button.nav-arrow")
    public WebElement expandToChangeLanguageOrCountry1;

    @FindBy(id = "icp-touch-link-country")
    public WebElement chooseACountryRegionForShoppingTheCurrentS;

    public void clickAmazonIn() {
        wait.until(ExpectedConditions.elementToBeClickable(amazonIn)).click();
    }

    public void clickDeliveringToMumbai() {
        wait.until(ExpectedConditions.elementToBeClickable(deliveringToMumbai)).click();
    }

    public void clickSearchAmazonIn() {
        wait.until(ExpectedConditions.elementToBeClickable(searchAmazonIn)).click();
    }

    public void typeIntoSearchAmazonIn(String text) {
        wait.until(ExpectedConditions.visibilityOf(searchAmazonIn)).clear();
        searchAmazonIn.sendKeys(text);
    }

    public void clickNavSearchSubmitButton() {
        wait.until(ExpectedConditions.elementToBeClickable(navSearchSubmitButton)).click();
    }

    public void typeIntoNavSearchSubmitButton(String text) {
        wait.until(ExpectedConditions.visibilityOf(navSearchSubmitButton)).clear();
        navSearchSubmitButton.sendKeys(text);
    }

    public void clickChooseALanguageForShoppingInAmazonIndiaThe() {
        wait.until(ExpectedConditions.elementToBeClickable(chooseALanguageForShoppingInAmazonIndiaThe)).click();
    }

    public void clickExpandToChangeLanguageOrCountry() {
        wait.until(ExpectedConditions.elementToBeClickable(expandToChangeLanguageOrCountry)).click();
    }

    public void selectFromExpandToChangeLanguageOrCountry(String value) {
        new Select(expandToChangeLanguageOrCountry).selectByVisibleText(value);
    }

    public void clickReturnsOrders() {
        wait.until(ExpectedConditions.elementToBeClickable(returnsOrders)).click();
    }

    public void clickItemsInCart() {
        wait.until(ExpectedConditions.elementToBeClickable(ItemsInCart)).click();
    }

    public void clickOpenAllCategoriesMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(openAllCategoriesMenu)).click();
    }

    public void clickPreviousSlide() {
        wait.until(ExpectedConditions.elementToBeClickable(previousSlide)).click();
    }

    public void clickA() {
        wait.until(ExpectedConditions.elementToBeClickable(a)).click();
    }

    public void clickNextSlide() {
        wait.until(ExpectedConditions.elementToBeClickable(nextSlide)).click();
    }

    public void clickA11() {
        wait.until(ExpectedConditions.elementToBeClickable(a11)).click();
    }

    public void clickSeeMoreFrom() {
        wait.until(ExpectedConditions.elementToBeClickable(seeMoreFrom)).click();
    }

    public void clickLiveVideoQuickDecorAmpOrganisingIdeasForA() {
        wait.until(ExpectedConditions.elementToBeClickable(liveVideoQuickDecorAmpOrganisingIdeasForA)).click();
    }

    public void clickDiv() {
        wait.until(ExpectedConditions.elementToBeClickable(div)).click();
    }

    public void clickDiv1() {
        wait.until(ExpectedConditions.elementToBeClickable(div1)).click();
    }

    public void clickDiv2() {
        wait.until(ExpectedConditions.elementToBeClickable(div2)).click();
    }

    public void clickWatchNow() {
        wait.until(ExpectedConditions.elementToBeClickable(watchNow)).click();
    }

    public void clickTapWatchNowToSeeBroadcastInImmersiveView() {
        wait.until(ExpectedConditions.elementToBeClickable(tapWatchNowToSeeBroadcastInImmersiveView)).click();
    }

    public void clickUnmute() {
        wait.until(ExpectedConditions.elementToBeClickable(unmute)).click();
    }

    public void clickPlay() {
        wait.until(ExpectedConditions.elementToBeClickable(play)).click();
    }

    public void clickEarnsCommissions() {
        wait.until(ExpectedConditions.elementToBeClickable(earnsCommissions)).click();
    }

    public void clickALOXECosmeticOrganizerBoxDrawersStoragePlast() {
        wait.until(ExpectedConditions.elementToBeClickable(aLOXECosmeticOrganizerBoxDrawersStoragePlast)).click();
    }

    public void clickALOXECosmeticOrganizer() {
        wait.until(ExpectedConditions.elementToBeClickable(aLOXECosmeticOrganizer)).click();
    }

    public void clickPlayAndWin() {
        wait.until(ExpectedConditions.elementToBeClickable(playAndWin)).click();
    }

    public void clickPlayNow() {
        wait.until(ExpectedConditions.elementToBeClickable(playNow)).click();
    }

    public void clickWatchMoreLivestreams() {
        wait.until(ExpectedConditions.elementToBeClickable(watchMoreLivestreams)).click();
    }

    public void clickBackToTop() {
        wait.until(ExpectedConditions.elementToBeClickable(backToTop)).click();
    }

    public void clickAboutAmazon() {
        wait.until(ExpectedConditions.elementToBeClickable(aboutAmazon)).click();
    }

    public void clickAmazonIndiaHome() {
        wait.until(ExpectedConditions.elementToBeClickable(amazonIndiaHome)).click();
    }

    public void clickChooseALanguageForShoppingCurrentSelectionI() {
        wait.until(ExpectedConditions.elementToBeClickable(chooseALanguageForShoppingCurrentSelectionI)).click();
    }

    public void selectFromChooseALanguageForShoppingCurrentSelectionI(String value) {
        new Select(chooseALanguageForShoppingCurrentSelectionI).selectByVisibleText(value);
    }

    public void clickExpandToChangeLanguageOrCountry1() {
        wait.until(ExpectedConditions.elementToBeClickable(expandToChangeLanguageOrCountry1)).click();
    }

    public void selectFromExpandToChangeLanguageOrCountry1(String value) {
        new Select(expandToChangeLanguageOrCountry1).selectByVisibleText(value);
    }

    public void clickChooseACountryRegionForShoppingTheCurrentS() {
        wait.until(ExpectedConditions.elementToBeClickable(chooseACountryRegionForShoppingTheCurrentS)).click();
    }

    public void selectFromChooseACountryRegionForShoppingTheCurrentS(String value) {
        new Select(chooseACountryRegionForShoppingTheCurrentS).selectByVisibleText(value);
    }

}
