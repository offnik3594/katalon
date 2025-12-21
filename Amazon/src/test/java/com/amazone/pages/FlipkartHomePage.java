package com.amazone.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class FlipkartHomePage {

    WebDriver driver;
    WebDriverWait wait;

    public FlipkartHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "a.YLCOuy")
    public WebElement flipkart;

    @FindBy(css = "button._2iLD__")
    public WebElement searchForProductsBrandsAndMore;

    @FindBy(name = "q")
    public WebElement searchForProductsBrandsAndMore1;

    @FindBy(css = "a._1TOQfO")
    public WebElement login;

    @FindBy(css = "a._1jKL3b")
    public WebElement login1;

    @FindBy(css = "a._3RX0a-")
    public WebElement cart;

    @FindBy(css = "a._1ch8e_")
    public WebElement minutes;

    @FindBy(css = "a._3n8fna1co")
    public WebElement a;

    @FindBy(css = "a._2jPK0r")
    public WebElement brandDirectory;

    @FindBy(css = "a._2HvN4k")
    public WebElement buyBuySale;

    @FindBy(css = "a.idEVeE")
    public WebElement mobiles;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a")
    public WebElement smartphones;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[2]")
    public WebElement backCovers;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[3]")
    public WebElement earbuds;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[4]")
    public WebElement smartwatches;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[5]")
    public WebElement fitnessBands;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[6]")
    public WebElement laptops1;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[7]")
    public WebElement gamingLaptops;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[8]")
    public WebElement bluetoothSpeakers;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[9]")
    public WebElement headphones;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[10]")
    public WebElement digitalCameras;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[11]")
    public WebElement homeTheatreSystems;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[12]")
    public WebElement refrigerators;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[13]")
    public WebElement washingMachines;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[15]")
    public WebElement waterPurifiers;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[16]")
    public WebElement mixerGrinders;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[17]")
    public WebElement electricKettles;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[19]")
    public WebElement irons;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[21]")
    public WebElement handbags;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[24]")
    public WebElement makeup;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[25]")
    public WebElement haircare;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[27]")
    public WebElement homeLighting;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[29]")
    public WebElement modularFurniture;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[30]")
    public WebElement sofaSets;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[31]")
    public WebElement bedsets;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[35]")
    public WebElement diapers;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[36]")
    public WebElement toys;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[37]")
    public WebElement scooters;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[38]")
    public WebElement motorcycles;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[39]")
    public WebElement electricVehicles;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[42]")
    public WebElement giftCards;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[43]")
    public WebElement superCoins;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[46]")
    public WebElement flipkartMinutes;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[48]")
    public WebElement flipkartExchangeStore;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[49]")
    public WebElement flipkartKilos;

    @FindBy(xpath = "/div[2]/footer/div/div[2]/div/div/a[50]")
    public WebElement flipkartOffers;

    @FindBy(css = "a.HlWMPX")
    public WebElement contactUs;

    @FindBy(xpath = "/div/div[3]/div/div[5]/div[4]/div/a")
    public WebElement facebook;

    @FindBy(xpath = "/div/div[3]/div/div[5]/div[4]/div[2]/a")
    public WebElement twitter;

    @FindBy(xpath = "/div/div[3]/div/div[5]/div[4]/div[3]/a")
    public WebElement youTube;

    @FindBy(xpath = "/div/div[3]/div/div[5]/div[4]/div[4]/a")
    public WebElement instagram;

    @FindBy(xpath = "/div[2]/footer/div/div[3]/div[2]/div/a")
    public WebElement becomeASeller1;

    @FindBy(xpath = "/div[2]/footer/div/div[3]/div[2]/div[2]/a")
    public WebElement advertise;

    @FindBy(xpath = "/div[2]/footer/div/div[3]/div[2]/div[3]/a")
    public WebElement giftCards1;

    @FindBy(xpath = "/div[2]/footer/div/div[3]/div[2]/div[4]/a")
    public WebElement helpCenter;

    public void clickFlipkart() {
        wait.until(ExpectedConditions.elementToBeClickable(flipkart)).click();
    }

    public void clickSearchForProductsBrandsAndMore() {
        wait.until(ExpectedConditions.elementToBeClickable(searchForProductsBrandsAndMore)).click();
    }

    public void typeIntoSearchForProductsBrandsAndMore(String text) {
        wait.until(ExpectedConditions.visibilityOf(searchForProductsBrandsAndMore)).clear();
        searchForProductsBrandsAndMore.sendKeys(text);
    }

    public void clickSearchForProductsBrandsAndMore1() {
        wait.until(ExpectedConditions.elementToBeClickable(searchForProductsBrandsAndMore1)).click();
    }

    public void typeIntoSearchForProductsBrandsAndMore1(String text) {
        wait.until(ExpectedConditions.visibilityOf(searchForProductsBrandsAndMore1)).clear();
        searchForProductsBrandsAndMore1.sendKeys(text);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(login)).click();
    }

    public void clickLogin1() {
        wait.until(ExpectedConditions.elementToBeClickable(login1)).click();
    }

    public void clickCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cart)).click();
    }

    public void clickMinutes() {
        wait.until(ExpectedConditions.elementToBeClickable(minutes)).click();
    }

    public void clickA() {
        wait.until(ExpectedConditions.elementToBeClickable(a)).click();
    }

    public void clickBrandDirectory() {
        wait.until(ExpectedConditions.elementToBeClickable(brandDirectory)).click();
    }

    public void clickBuyBuySale() {
        wait.until(ExpectedConditions.elementToBeClickable(buyBuySale)).click();
    }

    public void clickMobiles() {
        wait.until(ExpectedConditions.elementToBeClickable(mobiles)).click();
    }

    public void clickSmartphones() {
        wait.until(ExpectedConditions.elementToBeClickable(smartphones)).click();
    }

    public void typeIntoSmartphones(String text) {
        wait.until(ExpectedConditions.visibilityOf(smartphones)).clear();
        smartphones.sendKeys(text);
    }

    public void clickBackCovers() {
        wait.until(ExpectedConditions.elementToBeClickable(backCovers)).click();
    }

    public void clickEarbuds() {
        wait.until(ExpectedConditions.elementToBeClickable(earbuds)).click();
    }

    public void clickSmartwatches() {
        wait.until(ExpectedConditions.elementToBeClickable(smartwatches)).click();
    }

    public void clickFitnessBands() {
        wait.until(ExpectedConditions.elementToBeClickable(fitnessBands)).click();
    }

    public void clickLaptops1() {
        wait.until(ExpectedConditions.elementToBeClickable(laptops1)).click();
    }

    public void clickGamingLaptops() {
        wait.until(ExpectedConditions.elementToBeClickable(gamingLaptops)).click();
    }

    public void clickBluetoothSpeakers() {
        wait.until(ExpectedConditions.elementToBeClickable(bluetoothSpeakers)).click();
    }

    public void clickHeadphones() {
        wait.until(ExpectedConditions.elementToBeClickable(headphones)).click();
    }

    public void typeIntoHeadphones(String text) {
        wait.until(ExpectedConditions.visibilityOf(headphones)).clear();
        headphones.sendKeys(text);
    }

    public void clickDigitalCameras() {
        wait.until(ExpectedConditions.elementToBeClickable(digitalCameras)).click();
    }

    public void clickHomeTheatreSystems() {
        wait.until(ExpectedConditions.elementToBeClickable(homeTheatreSystems)).click();
    }

    public void clickRefrigerators() {
        wait.until(ExpectedConditions.elementToBeClickable(refrigerators)).click();
    }

    public void clickWashingMachines() {
        wait.until(ExpectedConditions.elementToBeClickable(washingMachines)).click();
    }

    public void clickWaterPurifiers() {
        wait.until(ExpectedConditions.elementToBeClickable(waterPurifiers)).click();
    }

    public void clickMixerGrinders() {
        wait.until(ExpectedConditions.elementToBeClickable(mixerGrinders)).click();
    }

    public void clickElectricKettles() {
        wait.until(ExpectedConditions.elementToBeClickable(electricKettles)).click();
    }

    public void clickIrons() {
        wait.until(ExpectedConditions.elementToBeClickable(irons)).click();
    }

    public void clickHandbags() {
        wait.until(ExpectedConditions.elementToBeClickable(handbags)).click();
    }

    public void clickMakeup() {
        wait.until(ExpectedConditions.elementToBeClickable(makeup)).click();
    }

    public void clickHaircare() {
        wait.until(ExpectedConditions.elementToBeClickable(haircare)).click();
    }

    public void clickHomeLighting() {
        wait.until(ExpectedConditions.elementToBeClickable(homeLighting)).click();
    }

    public void clickModularFurniture() {
        wait.until(ExpectedConditions.elementToBeClickable(modularFurniture)).click();
    }

    public void clickSofaSets() {
        wait.until(ExpectedConditions.elementToBeClickable(sofaSets)).click();
    }

    public void clickBedsets() {
        wait.until(ExpectedConditions.elementToBeClickable(bedsets)).click();
    }

    public void clickDiapers() {
        wait.until(ExpectedConditions.elementToBeClickable(diapers)).click();
    }

    public void clickToys() {
        wait.until(ExpectedConditions.elementToBeClickable(toys)).click();
    }

    public void clickScooters() {
        wait.until(ExpectedConditions.elementToBeClickable(scooters)).click();
    }

    public void clickMotorcycles() {
        wait.until(ExpectedConditions.elementToBeClickable(motorcycles)).click();
    }

    public void clickElectricVehicles() {
        wait.until(ExpectedConditions.elementToBeClickable(electricVehicles)).click();
    }

    public void clickGiftCards() {
        wait.until(ExpectedConditions.elementToBeClickable(giftCards)).click();
    }

    public void clickSuperCoins() {
        wait.until(ExpectedConditions.elementToBeClickable(superCoins)).click();
    }

    public void clickFlipkartMinutes() {
        wait.until(ExpectedConditions.elementToBeClickable(flipkartMinutes)).click();
    }

    public void clickFlipkartExchangeStore() {
        wait.until(ExpectedConditions.elementToBeClickable(flipkartExchangeStore)).click();
    }

    public void clickFlipkartKilos() {
        wait.until(ExpectedConditions.elementToBeClickable(flipkartKilos)).click();
    }

    public void clickFlipkartOffers() {
        wait.until(ExpectedConditions.elementToBeClickable(flipkartOffers)).click();
    }

    public void clickContactUs() {
        wait.until(ExpectedConditions.elementToBeClickable(contactUs)).click();
    }

    public void clickFacebook() {
        wait.until(ExpectedConditions.elementToBeClickable(facebook)).click();
    }

    public void clickTwitter() {
        wait.until(ExpectedConditions.elementToBeClickable(twitter)).click();
    }

    public void clickYouTube() {
        wait.until(ExpectedConditions.elementToBeClickable(youTube)).click();
    }

    public void clickInstagram() {
        wait.until(ExpectedConditions.elementToBeClickable(instagram)).click();
    }

    public void clickBecomeASeller1() {
        wait.until(ExpectedConditions.elementToBeClickable(becomeASeller1)).click();
    }

    public void clickAdvertise() {
        wait.until(ExpectedConditions.elementToBeClickable(advertise)).click();
    }

    public void clickGiftCards1() {
        wait.until(ExpectedConditions.elementToBeClickable(giftCards1)).click();
    }

    public void clickHelpCenter() {
        wait.until(ExpectedConditions.elementToBeClickable(helpCenter)).click();
    }

}
