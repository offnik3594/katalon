package com.amazone.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class FlipkartHomePage {

    WebDriver driver;

    public FlipkartHomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div/div/div/header/div/div/a")
    public WebElement flipkart;

    public void clickFlipkart() {
        flipkart.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div/div/div/header/div/div[2]/form/div/button")
    public WebElement searchForProductsBrandsAndMore;

    public void clickSearchForProductsBrandsAndMore() {
        searchForProductsBrandsAndMore.click();
    }

    @FindBy(name="q")
    public WebElement q;

    public void typeIntoQ(String text) {
        q.sendKeys(text);
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div/div/div/header/div[2]/div[2]/div/div/div/div/a")
    public WebElement login;

    public void clickLogin() {
        login.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div/div/div/header/div[2]/div[2]/div/div/div[2]/div[2]/a")
    public WebElement login;

    public void clickLogin() {
        login.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div/div/div/header/div[2]/div[3]/div/a")
    public WebElement element6;

    public void clickElement6() {
        element6.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div/div/div/header/div[2]/div[4]/div/a")
    public WebElement element7;

    public void clickElement7() {
        element7.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div/div/div/header/div[2]/div[5]/div/div/div/div/a")
    public WebElement element8;

    public void clickElement8() {
        element8.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div/div/div/div/div/div/a")
    public WebElement minutes;

    public void clickMinutes() {
        minutes.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div/div/div/div/div/div/a[2]")
    public WebElement mobilesTablets;

    public void clickMobilesTablets() {
        mobilesTablets.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div/div/div/div/div/div/a[3]")
    public WebElement tVsAppliances;

    public void clickTVsAppliances() {
        tVsAppliances.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div/div/div/div/div/div/a[4]")
    public WebElement electronics;

    public void clickElectronics() {
        electronics.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div/div/div/div/div/div/a[5]")
    public WebElement fashion;

    public void clickFashion() {
        fashion.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div/div/div/div/div/div/a[6]")
    public WebElement homeKitchen;

    public void clickHomeKitchen() {
        homeKitchen.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div/div/div/div/div/div/a[7]")
    public WebElement beautyToys;

    public void clickBeautyToys() {
        beautyToys.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div/div/div/div/div/div/a[8]")
    public WebElement furniture;

    public void clickFurniture() {
        furniture.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div/div/div/div/div/div/a[9]")
    public WebElement flightBookings;

    public void clickFlightBookings() {
        flightBookings.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div/div/div/div/div/div/a[10]")
    public WebElement grocery;

    public void clickGrocery() {
        grocery.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[2]/div/div/div/div/div/div/div/div/div/div/div/div/div/a")
    public WebElement element19;

    public void clickElement19() {
        element19.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[2]/div/div/div/div/div/div/div/div/div/div[2]/div/div/div/a")
    public WebElement element20;

    public void clickElement20() {
        element20.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[2]/div/div/div/div/div/div/div/div/div/div[3]/div/div/div/a")
    public WebElement element21;

    public void clickElement21() {
        element21.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[2]/div/div/div/div/div/div/div/div/div/div[4]/div/div/div/a")
    public WebElement element22;

    public void clickElement22() {
        element22.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[2]/div/div/div/div/div/div/div/div/div/div[5]/div/div/div/a")
    public WebElement element23;

    public void clickElement23() {
        element23.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[2]/div/div/div/div/div/div/div/div/div/div[6]/div/div/div/a")
    public WebElement element24;

    public void clickElement24() {
        element24.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[2]/div/div/div/div/div/div/div/div/div/div[7]/div/div/div/a")
    public WebElement element25;

    public void clickElement25() {
        element25.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[2]/div/div/div/div/div/div/div/div/div/div[8]/div/div/div/a")
    public WebElement element26;

    public void clickElement26() {
        element26.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[2]/div/div/div/div/div/div/div/div/div/div[9]/div/div/div/a")
    public WebElement element27;

    public void clickElement27() {
        element27.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[2]/div/div/div/div/div/div/div/div/div/div[10]/div/div/div/a")
    public WebElement element28;

    public void clickElement28() {
        element28.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[3]/div/div/div/div/div/div/div[2]/div/div/div/div/div/div/div/a")
    public WebElement appleIPhone16From55999;

    public void clickAppleIPhone16From55999() {
        appleIPhone16From55999.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[3]/div/div/div/div/div/div/div[2]/div/div/div/div[2]/div/div/div/a")
    public WebElement vivoT4x5GFrom14999;

    public void clickVivoT4x5GFrom14999() {
        vivoT4x5GFrom14999.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[3]/div/div/div/div/div/div/div[2]/div/div/div/div[3]/div/div/div/a")
    public WebElement vivoT4Lite5GJust11249;

    public void clickVivoT4Lite5GJust11249() {
        vivoT4Lite5GJust11249.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[3]/div/div/div/div/div/div/div[2]/div/div/div/div[4]/div/div/div/a")
    public WebElement oPPOK135GFrom16999;

    public void clickOPPOK135GFrom16999() {
        oPPOK135GFrom16999.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[3]/div/div/div/div/div/div/div[2]/div/div/div/div[5]/div/div/div/a")
    public WebElement galaxyS24FE5GFrom31999;

    public void clickGalaxyS24FE5GFrom31999() {
        galaxyS24FE5GFrom31999.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[3]/div/div/div/div/div/div/div[2]/div/div/div/div[6]/div/div/div/a")
    public WebElement motoG965GJust17999;

    public void clickMotoG965GJust17999() {
        motoG965GJust17999.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[3]/div/div/div/div/div/div/div[2]/div/div/div/div[7]/div/div/div/a")
    public WebElement vivoT4R5GFrom19624;

    public void clickVivoT4R5GFrom19624() {
        vivoT4R5GFrom19624.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[3]/div/div/div/div/div/div/div[2]/div/div/div/div[8]/div/div/div/a")
    public WebElement galaxyS245GFrom40999;

    public void clickGalaxyS245GFrom40999() {
        galaxyS245GFrom40999.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[5]/div/div/div/div/div/div/div/div/div/div/a")
    public WebElement element37;

    public void clickElement37() {
        element37.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[5]/div/div/div/div/div/div/div[2]/div/div/div/a")
    public WebElement element38;

    public void clickElement38() {
        element38.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[5]/div/div/div/div/div/div/div[3]/div/div/div/a")
    public WebElement element39;

    public void clickElement39() {
        element39.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[6]/div/div/div/div/div/div/div/div/div/div/a")
    public WebElement element40;

    public void clickElement40() {
        element40.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[6]/div/div/div/div/div/div/div[2]/div/div/div/a")
    public WebElement element41;

    public void clickElement41() {
        element41.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div[6]/div/div/div/div/div/div/div[3]/div/div/div/a")
    public WebElement element42;

    public void clickElement42() {
        element42.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div/a")
    public WebElement brandDirectory;

    public void clickBrandDirectory() {
        brandDirectory.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a")
    public WebElement buyBuySale;

    public void clickBuyBuySale() {
        buyBuySale.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[2]")
    public WebElement christmasSale;

    public void clickChristmasSale() {
        christmasSale.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[3]")
    public WebElement rayBanMetaSmartGlasses;

    public void clickRayBanMetaSmartGlasses() {
        rayBanMetaSmartGlasses.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[4]")
    public WebElement blackFridaySale;

    public void clickBlackFridaySale() {
        blackFridaySale.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[5]")
    public WebElement mOTOROLAG67Power5G;

    public void clickMOTOROLAG67Power5G() {
        mOTOROLAG67Power5G.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[6]")
    public WebElement weddingSale;

    public void clickWeddingSale() {
        weddingSale.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[7]")
    public WebElement lehenga;

    public void clickLehenga() {
        lehenga.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[8]")
    public WebElement googlePixel10ProFold;

    public void clickGooglePixel10ProFold() {
        googlePixel10ProFold.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[9]")
    public WebElement iPhone17;

    public void clickIPhone17() {
        iPhone17.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[10]")
    public WebElement iPhoneAir;

    public void clickIPhoneAir() {
        iPhoneAir.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[11]")
    public WebElement vivoV60e;

    public void clickVivoV60e() {
        vivoV60e.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[12]")
    public WebElement motoG06Power5g;

    public void clickMotoG06Power5g() {
        motoG06Power5g.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[13]")
    public WebElement iPhone17ProMax;

    public void clickIPhone17ProMax() {
        iPhone17ProMax.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[14]")
    public WebElement googlePixel10;

    public void clickGooglePixel10() {
        googlePixel10.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[15]")
    public WebElement googlePixel10Pro;

    public void clickGooglePixel10Pro() {
        googlePixel10Pro.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[16]")
    public WebElement googlePixel10ProXL;

    public void clickGooglePixel10ProXL() {
        googlePixel10ProXL.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[17]")
    public WebElement samsungGalaxyZFlip75G;

    public void clickSamsungGalaxyZFlip75G() {
        samsungGalaxyZFlip75G.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[18]")
    public WebElement rEDMINote14SE5G;

    public void clickREDMINote14SE5G() {
        rEDMINote14SE5G.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[19]")
    public WebElement mensWatch;

    public void clickMensWatch() {
        mensWatch.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[20]")
    public WebElement menSJackets;

    public void clickMenSJackets() {
        menSJackets.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[21]")
    public WebElement nothingPhone3;

    public void clickNothingPhone3() {
        nothingPhone3.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[22]")
    public WebElement soundbars;

    public void clickSoundbars() {
        soundbars.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[23]")
    public WebElement rings;

    public void clickRings() {
        rings.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[24]")
    public WebElement earrings;

    public void clickEarrings() {
        earrings.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[25]")
    public WebElement sonySoundbars;

    public void clickSonySoundbars() {
        sonySoundbars.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[26]")
    public WebElement jewellery;

    public void clickJewellery() {
        jewellery.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[27]")
    public WebElement airpods;

    public void clickAirpods() {
        airpods.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[28]")
    public WebElement jBLSoundbars;

    public void clickJBLSoundbars() {
        jBLSoundbars.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[29]")
    public WebElement urbnPowerBanks;

    public void clickUrbnPowerBanks() {
        urbnPowerBanks.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[30]")
    public WebElement boultWirelessEarphones;

    public void clickBoultWirelessEarphones() {
        boultWirelessEarphones.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[31]")
    public WebElement boseSoundbars;

    public void clickBoseSoundbars() {
        boseSoundbars.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[32]")
    public WebElement oneplusWirelessEarphones;

    public void clickOneplusWirelessEarphones() {
        oneplusWirelessEarphones.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[33]")
    public WebElement vivoXFold5;

    public void clickVivoXFold5() {
        vivoXFold5.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[34]")
    public WebElement mOTOROLAEdge605G;

    public void clickMOTOROLAEdge605G() {
        mOTOROLAEdge605G.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[35]")
    public WebElement sAMSUNGGalaxyS25Edge;

    public void clickSAMSUNGGalaxyS25Edge() {
        sAMSUNGGalaxyS25Edge.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[36]")
    public WebElement mOTOROLARazr60;

    public void clickMOTOROLARazr60() {
        mOTOROLARazr60.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[37]")
    public WebElement cMFPhone2Pro;

    public void clickCMFPhone2Pro() {
        cMFPhone2Pro.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[38]")
    public WebElement googlePixel9A;

    public void clickGooglePixel9A() {
        googlePixel9A.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[39]")
    public WebElement sAMSUNGF16;

    public void clickSAMSUNGF16() {
        sAMSUNGF16.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[40]")
    public WebElement nothingPhone3a;

    public void clickNothingPhone3a() {
        nothingPhone3a.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[41]")
    public WebElement iPhone16e;

    public void clickIPhone16e() {
        iPhone16e.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[42]")
    public WebElement sAMSUNGGalaxyS25Ultra;

    public void clickSAMSUNGGalaxyS25Ultra() {
        sAMSUNGGalaxyS25Ultra.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[43]")
    public WebElement sAMSUNGGalaxyS25Plus;

    public void clickSAMSUNGGalaxyS25Plus() {
        sAMSUNGGalaxyS25Plus.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[44]")
    public WebElement sAMSUNGGalaxyS25;

    public void clickSAMSUNGGalaxyS25() {
        sAMSUNGGalaxyS25.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[45]")
    public WebElement iPhone16;

    public void clickIPhone16() {
        iPhone16.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[46]")
    public WebElement iPhone16Plus;

    public void clickIPhone16Plus() {
        iPhone16Plus.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[47]")
    public WebElement iPhone16Pro;

    public void clickIPhone16Pro() {
        iPhone16Pro.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[48]")
    public WebElement iPhone16ProMax;

    public void clickIPhone16ProMax() {
        iPhone16ProMax.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[49]")
    public WebElement vivoV50;

    public void clickVivoV50() {
        vivoV50.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[50]")
    public WebElement oPPOReno13Pro;

    public void clickOPPOReno13Pro() {
        oPPOReno13Pro.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[51]")
    public WebElement pOCOX7;

    public void clickPOCOX7() {
        pOCOX7.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[52]")
    public WebElement realme14ProPlus;

    public void clickRealme14ProPlus() {
        realme14ProPlus.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[53]")
    public WebElement rEDMINote14Pro5G;

    public void clickREDMINote14Pro5G() {
        rEDMINote14Pro5G.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[54]")
    public WebElement oPPOFindX8;

    public void clickOPPOFindX8() {
        oPPOFindX8.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[55]")
    public WebElement cMFByNothingPhone1;

    public void clickCMFByNothingPhone1() {
        cMFByNothingPhone1.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[56]")
    public WebElement infinixNote40Pro5G;

    public void clickInfinixNote40Pro5G() {
        infinixNote40Pro5G.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[57]")
    public WebElement iPhone15;

    public void clickIPhone15() {
        iPhone15.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[58]")
    public WebElement infinixNote405G;

    public void clickInfinixNote405G() {
        infinixNote405G.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[59]")
    public WebElement vivoX100;

    public void clickVivoX100() {
        vivoX100.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[60]")
    public WebElement sAMSUNGFlip5;

    public void clickSAMSUNGFlip5() {
        sAMSUNGFlip5.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[61]")
    public WebElement sAMSUNGFold5;

    public void clickSAMSUNGFold5() {
        sAMSUNGFold5.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[62]")
    public WebElement flipkartAxisBankSuperEliteCreditCard;

    public void clickFlipkartAxisBankSuperEliteCreditCard() {
        flipkartAxisBankSuperEliteCreditCard.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[63]")
    public WebElement 5GMobilePhones;

    public void click5GMobilePhones() {
        5GMobilePhones.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[64]")
    public WebElement grievanceRedressal;

    public void clickGrievanceRedressal() {
        grievanceRedressal.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[65]")
    public WebElement trackOrders;

    public void clickTrackOrders() {
        trackOrders.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[2]/a[66]")
    public WebElement manageOrders;

    public void clickManageOrders() {
        manageOrders.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a")
    public WebElement mOBILES;

    public void clickMOBILES() {
        mOBILES.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[2]")
    public WebElement infinixSMART10;

    public void clickInfinixSMART10() {
        infinixSMART10.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[3]")
    public WebElement oPPOReno14Pro;

    public void clickOPPOReno14Pro() {
        oPPOReno14Pro.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[4]")
    public WebElement motorolaG645G;

    public void clickMotorolaG645G() {
        motorolaG645G.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[5]")
    public WebElement oPPOReno12;

    public void clickOPPOReno12() {
        oPPOReno12.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[6]")
    public WebElement motorolaG455G;

    public void clickMotorolaG455G() {
        motorolaG455G.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[7]")
    public WebElement motorolaEdge50Fusion;

    public void clickMotorolaEdge50Fusion() {
        motorolaEdge50Fusion.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[8]")
    public WebElement realme125G;

    public void clickRealme125G() {
        realme125G.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[9]")
    public WebElement infinixSmart8;

    public void clickInfinixSmart8() {
        infinixSmart8.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[10]")
    public WebElement vivoV30;

    public void clickVivoV30() {
        vivoV30.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[11]")
    public WebElement samsungGalaxyS245G;

    public void clickSamsungGalaxyS245G() {
        samsungGalaxyS245G.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[12]")
    public WebElement infinixHOT30i;

    public void clickInfinixHOT30i() {
        infinixHOT30i.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[13]")
    public WebElement realme10Pro5G;

    public void clickRealme10Pro5G() {
        realme10Pro5G.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[14]")
    public WebElement motorola5gPhone;

    public void clickMotorola5gPhone() {
        motorola5gPhone.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[15]")
    public WebElement realme5gSmartphone;

    public void clickRealme5gSmartphone() {
        realme5gSmartphone.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[16]")
    public WebElement apple5gPhone;

    public void clickApple5gPhone() {
        apple5gPhone.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[17]")
    public WebElement iqoo5gPhones;

    public void clickIqoo5gPhones() {
        iqoo5gPhones.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[18]")
    public WebElement oneplus5gPhones;

    public void clickOneplus5gPhones() {
        oneplus5gPhones.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[19]")
    public WebElement vivo5gPhones;

    public void clickVivo5gPhones() {
        vivo5gPhones.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[20]")
    public WebElement oppo5gSmartPhones;

    public void clickOppo5gSmartPhones() {
        oppo5gSmartPhones.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[21]")
    public WebElement 4GMobile;

    public void click4GMobile() {
        4GMobile.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[22]")
    public WebElement nokiaMobile;

    public void clickNokiaMobile() {
        nokiaMobile.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[23]")
    public WebElement samsungMobile;

    public void clickSamsungMobile() {
        samsungMobile.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[24]")
    public WebElement oppoMobile;

    public void clickOppoMobile() {
        oppoMobile.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[25]")
    public WebElement vivoMobile;

    public void clickVivoMobile() {
        vivoMobile.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[3]/a[26]")
    public WebElement appleMobile;

    public void clickAppleMobile() {
        appleMobile.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[4]/a")
    public WebElement cAMERA;

    public void clickCAMERA() {
        cAMERA.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[4]/a[2]")
    public WebElement goProActionCamera;

    public void clickGoProActionCamera() {
        goProActionCamera.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[4]/a[3]")
    public WebElement nikonCamera;

    public void clickNikonCamera() {
        nikonCamera.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[4]/a[4]")
    public WebElement canonCamera;

    public void clickCanonCamera() {
        canonCamera.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[4]/a[5]")
    public WebElement sonyCamera;

    public void clickSonyCamera() {
        sonyCamera.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[4]/a[6]")
    public WebElement canonDSLR;

    public void clickCanonDSLR() {
        canonDSLR.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[4]/a[7]")
    public WebElement nikonDSLR;

    public void clickNikonDSLR() {
        nikonDSLR.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a")
    public WebElement lAPTOPS;

    public void clickLAPTOPS() {
        lAPTOPS.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[2]")
    public WebElement asusROGAlly;

    public void clickAsusROGAlly() {
        asusROGAlly.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[3]")
    public WebElement macBookProM2;

    public void clickMacBookProM2() {
        macBookProM2.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[4]")
    public WebElement premiumLaptop;

    public void clickPremiumLaptop() {
        premiumLaptop.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[5]")
    public WebElement aSUSROGStrixSCAR162023CoreI913thGen;

    public void clickASUSROGStrixSCAR162023CoreI913thGen() {
        aSUSROGStrixSCAR162023CoreI913thGen.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[6]")
    public WebElement aSUSROGZephyrusM162023CoreI913thGen;

    public void clickASUSROGZephyrusM162023CoreI913thGen() {
        aSUSROGZephyrusM162023CoreI913thGen.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[7]")
    public WebElement aSUSZenbook14OLED2022;

    public void clickASUSZenbook14OLED2022() {
        aSUSZenbook14OLED2022.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[8]")
    public WebElement realmeBookPrimeCoreI511thGen;

    public void clickRealmeBookPrimeCoreI511thGen() {
        realmeBookPrimeCoreI511thGen.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[9]")
    public WebElement microsoftSurfaceGoPentium128GB;

    public void clickMicrosoftSurfaceGoPentium128GB() {
        microsoftSurfaceGoPentium128GB.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[10]")
    public WebElement appleLaptops;

    public void clickAppleLaptops() {
        appleLaptops.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[11]")
    public WebElement acerLaptops;

    public void clickAcerLaptops() {
        acerLaptops.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[12]")
    public WebElement lenovoLaptops;

    public void clickLenovoLaptops() {
        lenovoLaptops.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[13]")
    public WebElement dellLaptops;

    public void clickDellLaptops() {
        dellLaptops.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[14]")
    public WebElement asusLaptops;

    public void clickAsusLaptops() {
        asusLaptops.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[15]")
    public WebElement hPLaptops;

    public void clickHPLaptops() {
        hPLaptops.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[16]")
    public WebElement msiLaptops;

    public void clickMsiLaptops() {
        msiLaptops.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[17]")
    public WebElement samsungLaptops;

    public void clickSamsungLaptops() {
        samsungLaptops.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[18]")
    public WebElement 2In1Laptops;

    public void click2In1Laptops() {
        2In1Laptops.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[19]")
    public WebElement infinixINBookY1Plus;

    public void clickInfinixINBookY1Plus() {
        infinixINBookY1Plus.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[20]")
    public WebElement sAMSUNGGalaxyBook3;

    public void clickSAMSUNGGalaxyBook3() {
        sAMSUNGGalaxyBook3.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[5]/a[21]")
    public WebElement 12thGenIntelCoreLaptops;

    public void click12thGenIntelCoreLaptops() {
        12thGenIntelCoreLaptops.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a")
    public WebElement tVS;

    public void clickTVS() {
        tVS.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a[2]")
    public WebElement tV;

    public void clickTV() {
        tV.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a[3]")
    public WebElement lGTV;

    public void clickLGTV() {
        lGTV.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a[4]")
    public WebElement sonyTV;

    public void clickSonyTV() {
        sonyTV.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a[5]")
    public WebElement samsungTV;

    public void clickSamsungTV() {
        samsungTV.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a[6]")
    public WebElement tCLTV;

    public void clickTCLTV() {
        tCLTV.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a[7]")
    public WebElement miTV;

    public void clickMiTV() {
        miTV.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a[8]")
    public WebElement panasonicTV;

    public void clickPanasonicTV() {
        panasonicTV.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a[9]")
    public WebElement onePlusTVs;

    public void clickOnePlusTVs() {
        onePlusTVs.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a[10]")
    public WebElement iffalconTv;

    public void clickIffalconTv() {
        iffalconTv.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a[11]")
    public WebElement 32InchTV;

    public void click32InchTV() {
        32InchTV.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a[12]")
    public WebElement 40InchTV;

    public void click40InchTV() {
        40InchTV.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a[13]")
    public WebElement 43InchTV;

    public void click43InchTV() {
        43InchTV.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a[14]")
    public WebElement 50InchTV;

    public void click50InchTV() {
        50InchTV.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a[15]")
    public WebElement 55InchTV;

    public void click55InchTV() {
        55InchTV.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a[16]")
    public WebElement 65InchTV;

    public void click65InchTV() {
        65InchTV.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a[17]")
    public WebElement 75InchTV;

    public void click75InchTV() {
        75InchTV.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a[18]")
    public WebElement lEDTV;

    public void clickLEDTV() {
        lEDTV.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a[19]")
    public WebElement oLEDTV;

    public void clickOLEDTV() {
        oLEDTV.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[6]/a[20]")
    public WebElement qLEDTV;

    public void clickQLEDTV() {
        qLEDTV.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[7]/a")
    public WebElement electricCookers;

    public void clickElectricCookers() {
        electricCookers.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[7]/a[2]")
    public WebElement airFryer;

    public void clickAirFryer() {
        airFryer.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[7]/a[3]")
    public WebElement sandwichMaker;

    public void clickSandwichMaker() {
        sandwichMaker.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[7]/a[4]")
    public WebElement electricJugHeaterTravelKettles;

    public void clickElectricJugHeaterTravelKettles() {
        electricJugHeaterTravelKettles.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[7]/a[5]")
    public WebElement inductionCooktops;

    public void clickInductionCooktops() {
        inductionCooktops.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[7]/a[6]")
    public WebElement invertersStabilizer;

    public void clickInvertersStabilizer() {
        invertersStabilizer.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[7]/a[7]")
    public WebElement wetGrinders;

    public void clickWetGrinders() {
        wetGrinders.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[7]/a[8]")
    public WebElement frenchPress;

    public void clickFrenchPress() {
        frenchPress.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[7]/a[9]")
    public WebElement milkCoffeeFrother;

    public void clickMilkCoffeeFrother() {
        milkCoffeeFrother.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[7]/a[10]")
    public WebElement chimneys;

    public void clickChimneys() {
        chimneys.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[7]/a[11]")
    public WebElement microwaveOvens;

    public void clickMicrowaveOvens() {
        microwaveOvens.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[7]/a[12]")
    public WebElement vacuumCleaners;

    public void clickVacuumCleaners() {
        vacuumCleaners.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[7]/a[13]")
    public WebElement fan;

    public void clickFan() {
        fan.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a")
    public WebElement cLOTHING;

    public void clickCLOTHING() {
        cLOTHING.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[2]")
    public WebElement sarees;

    public void clickSarees() {
        sarees.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[3]")
    public WebElement menSJeans;

    public void clickMenSJeans() {
        menSJeans.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[4]")
    public WebElement tops;

    public void clickTops() {
        tops.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[5]")
    public WebElement mensFootwear;

    public void clickMensFootwear() {
        mensFootwear.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[6]")
    public WebElement shacket;

    public void clickShacket() {
        shacket.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[7]")
    public WebElement designerBlouses;

    public void clickDesignerBlouses() {
        designerBlouses.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[8]")
    public WebElement womenSHaldiDress;

    public void clickWomenSHaldiDress() {
        womenSHaldiDress.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[9]")
    public WebElement womenSMehndiDress;

    public void clickWomenSMehndiDress() {
        womenSMehndiDress.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[10]")
    public WebElement lavenderSaree;

    public void clickLavenderSaree() {
        lavenderSaree.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[11]")
    public WebElement blouseDesigns;

    public void clickBlouseDesigns() {
        blouseDesigns.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[12]")
    public WebElement shirts;

    public void clickShirts() {
        shirts.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[13]")
    public WebElement cottonSareeBlouseDesigns;

    public void clickCottonSareeBlouseDesigns() {
        cottonSareeBlouseDesigns.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[14]")
    public WebElement tshirts;

    public void clickTshirts() {
        tshirts.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[15]")
    public WebElement menSBlazer;

    public void clickMenSBlazer() {
        menSBlazer.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[16]")
    public WebElement dresses;

    public void clickDresses() {
        dresses.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[17]")
    public WebElement onePieces;

    public void clickOnePieces() {
        onePieces.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[18]")
    public WebElement readymadeSaree;

    public void clickReadymadeSaree() {
        readymadeSaree.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[19]")
    public WebElement groomWeddingSherwani;

    public void clickGroomWeddingSherwani() {
        groomWeddingSherwani.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[20]")
    public WebElement designerSalwarSuits;

    public void clickDesignerSalwarSuits() {
        designerSalwarSuits.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[21]")
    public WebElement bra;

    public void clickBra() {
        bra.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[22]")
    public WebElement trackPant;

    public void clickTrackPant() {
        trackPant.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[23]")
    public WebElement mensKurta;

    public void clickMensKurta() {
        mensKurta.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[24]")
    public WebElement partyDresses;

    public void clickPartyDresses() {
        partyDresses.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[25]")
    public WebElement palazzoSuits;

    public void clickPalazzoSuits() {
        palazzoSuits.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[26]")
    public WebElement anarkali;

    public void clickAnarkali() {
        anarkali.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[27]")
    public WebElement gowns;

    public void clickGowns() {
        gowns.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[28]")
    public WebElement cutOutDress;

    public void clickCutOutDress() {
        cutOutDress.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[29]")
    public WebElement salwarSuits;

    public void clickSalwarSuits() {
        salwarSuits.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[30]")
    public WebElement kurtis;

    public void clickKurtis() {
        kurtis.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[31]")
    public WebElement kurtaSetForWomen;

    public void clickKurtaSetForWomen() {
        kurtaSetForWomen.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[32]")
    public WebElement designerSarees;

    public void clickDesignerSarees() {
        designerSarees.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[33]")
    public WebElement leggings;

    public void clickLeggings() {
        leggings.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[34]")
    public WebElement shorts;

    public void clickShorts() {
        shorts.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[35]")
    public WebElement georgetteSarees;

    public void clickGeorgetteSarees() {
        georgetteSarees.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[36]")
    public WebElement ethnicWear;

    public void clickEthnicWear() {
        ethnicWear.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[37]")
    public WebElement blouseBackDesign;

    public void clickBlouseBackDesign() {
        blouseBackDesign.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[8]/a[38]")
    public WebElement jodhpurPants;

    public void clickJodhpurPants() {
        jodhpurPants.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a")
    public WebElement adidasShoes;

    public void clickAdidasShoes() {
        adidasShoes.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a[2]")
    public WebElement reebokShoes;

    public void clickReebokShoes() {
        reebokShoes.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a[3]")
    public WebElement nikeShoes;

    public void clickNikeShoes() {
        nikeShoes.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a[4]")
    public WebElement pumaShoes;

    public void clickPumaShoes() {
        pumaShoes.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a[5]")
    public WebElement boots;

    public void clickBoots() {
        boots.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a[6]")
    public WebElement bataShoes;

    public void clickBataShoes() {
        bataShoes.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a[7]")
    public WebElement crocs;

    public void clickCrocs() {
        crocs.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a[8]")
    public WebElement woodlandShoes;

    public void clickWoodlandShoes() {
        woodlandShoes.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a[9]")
    public WebElement skechersShoes;

    public void clickSkechersShoes() {
        skechersShoes.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a[10]")
    public WebElement sneakers;

    public void clickSneakers() {
        sneakers.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a[11]")
    public WebElement womensBoots;

    public void clickWomensBoots() {
        womensBoots.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a[12]")
    public WebElement sportsShoes;

    public void clickSportsShoes() {
        sportsShoes.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a[13]")
    public WebElement loafers;

    public void clickLoafers() {
        loafers.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a[14]")
    public WebElement sandals;

    public void clickSandals() {
        sandals.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a[15]")
    public WebElement lottoSportsShoes;

    public void clickLottoSportsShoes() {
        lottoSportsShoes.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a[16]")
    public WebElement casualShoes;

    public void clickCasualShoes() {
        casualShoes.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a[17]")
    public WebElement womensSkechersShoes;

    public void clickWomensSkechersShoes() {
        womensSkechersShoes.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a[18]")
    public WebElement asicsSportsShoes;

    public void clickAsicsSportsShoes() {
        asicsSportsShoes.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a[19]")
    public WebElement formalShoes;

    public void clickFormalShoes() {
        formalShoes.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[9]/a[20]")
    public WebElement schoolShoes;

    public void clickSchoolShoes() {
        schoolShoes.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[10]/a")
    public WebElement gROCERIES;

    public void clickGROCERIES() {
        gROCERIES.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[10]/a[2]")
    public WebElement phonePeGroceryVoucher;

    public void clickPhonePeGroceryVoucher() {
        phonePeGroceryVoucher.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[10]/a[3]")
    public WebElement handWash;

    public void clickHandWash() {
        handWash.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[10]/a[4]")
    public WebElement soap;

    public void clickSoap() {
        soap.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[10]/a[5]")
    public WebElement cashewNuts;

    public void clickCashewNuts() {
        cashewNuts.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[10]/a[6]")
    public WebElement sunflowerOil;

    public void clickSunflowerOil() {
        sunflowerOil.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[10]/a[7]")
    public WebElement eggs;

    public void clickEggs() {
        eggs.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[10]/a[8]")
    public WebElement toiletCleaner;

    public void clickToiletCleaner() {
        toiletCleaner.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[10]/a[9]")
    public WebElement harpicToiletCleaner;

    public void clickHarpicToiletCleaner() {
        harpicToiletCleaner.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[10]/a[10]")
    public WebElement dettolSoap;

    public void clickDettolSoap() {
        dettolSoap.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[10]/a[11]")
    public WebElement mustardOil;

    public void clickMustardOil() {
        mustardOil.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[10]/a[12]")
    public WebElement biscuits;

    public void clickBiscuits() {
        biscuits.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[10]/a[13]")
    public WebElement cheese;

    public void clickCheese() {
        cheese.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[10]/a[14]")
    public WebElement patanjaliAtta;

    public void clickPatanjaliAtta() {
        patanjaliAtta.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[10]/a[15]")
    public WebElement fortuneOil;

    public void clickFortuneOil() {
        fortuneOil.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[10]/a[16]")
    public WebElement aashirvaadAtta;

    public void clickAashirvaadAtta() {
        aashirvaadAtta.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[10]/a[17]")
    public WebElement tea;

    public void clickTea() {
        tea.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a")
    public WebElement bESTSELLINGONFLIPKART;

    public void clickBESTSELLINGONFLIPKART() {
        bESTSELLINGONFLIPKART.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[2]")
    public WebElement bestGasGeyser;

    public void clickBestGasGeyser() {
        bestGasGeyser.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[3]")
    public WebElement kitchenGeyser;

    public void clickKitchenGeyser() {
        kitchenGeyser.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[4]")
    public WebElement nutriBlenders;

    public void clickNutriBlenders() {
        nutriBlenders.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[5]")
    public WebElement portableAirCooler;

    public void clickPortableAirCooler() {
        portableAirCooler.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[6]")
    public WebElement bestAirCooler;

    public void clickBestAirCooler() {
        bestAirCooler.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[7]")
    public WebElement bags;

    public void clickBags() {
        bags.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[8]")
    public WebElement womenSWatch;

    public void clickWomenSWatch() {
        womenSWatch.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[9]")
    public WebElement hitachiRefrigerator3Door;

    public void clickHitachiRefrigerator3Door() {
        hitachiRefrigerator3Door.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[10]")
    public WebElement books;

    public void clickBooks() {
        books.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[11]")
    public WebElement candles;

    public void clickCandles() {
        candles.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[12]")
    public WebElement helmets;

    public void clickHelmets() {
        helmets.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[13]")
    public WebElement wallClocks;

    public void clickWallClocks() {
        wallClocks.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[14]")
    public WebElement babyFood;

    public void clickBabyFood() {
        babyFood.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[15]")
    public WebElement chocolates;

    public void clickChocolates() {
        chocolates.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[16]")
    public WebElement calculators;

    public void clickCalculators() {
        calculators.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[17]")
    public WebElement lipsticks;

    public void clickLipsticks() {
        lipsticks.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[18]")
    public WebElement mask;

    public void clickMask() {
        mask.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[19]")
    public WebElement bangles;

    public void clickBangles() {
        bangles.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[20]")
    public WebElement vertivUPS;

    public void clickVertivUPS() {
        vertivUPS.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[21]")
    public WebElement fastrackWatches;

    public void clickFastrackWatches() {
        fastrackWatches.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[22]")
    public WebElement wallets;

    public void clickWallets() {
        wallets.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[23]")
    public WebElement goldCoins;

    public void clickGoldCoins() {
        goldCoins.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[24]")
    public WebElement realmePadMini;

    public void clickRealmePadMini() {
        realmePadMini.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[25]")
    public WebElement conektSW2Smartwatch;

    public void clickConektSW2Smartwatch() {
        conektSW2Smartwatch.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[26]")
    public WebElement miviDuoPodsA350;

    public void clickMiviDuoPodsA350() {
        miviDuoPodsA350.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[11]/a[27]")
    public WebElement speakerCleaner;

    public void clickSpeakerCleaner() {
        speakerCleaner.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a")
    public WebElement fURNITURE;

    public void clickFURNITURE() {
        fURNITURE.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a[2]")
    public WebElement furniture;

    public void clickFurniture() {
        furniture.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a[3]")
    public WebElement beds;

    public void clickBeds() {
        beds.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a[4]")
    public WebElement diningSets;

    public void clickDiningSets() {
        diningSets.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a[5]")
    public WebElement wardrobes;

    public void clickWardrobes() {
        wardrobes.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a[6]")
    public WebElement tVUnits;

    public void clickTVUnits() {
        tVUnits.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a[7]")
    public WebElement tables;

    public void clickTables() {
        tables.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a[8]")
    public WebElement chairs;

    public void clickChairs() {
        chairs.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a[9]")
    public WebElement shelves;

    public void clickShelves() {
        shelves.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a[10]")
    public WebElement beanBags;

    public void clickBeanBags() {
        beanBags.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a[11]")
    public WebElement officeChairs;

    public void clickOfficeChairs() {
        officeChairs.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a[12]")
    public WebElement computerTable;

    public void clickComputerTable() {
        computerTable.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a[13]")
    public WebElement officeTables;

    public void clickOfficeTables() {
        officeTables.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a[14]")
    public WebElement redSofa;

    public void clickRedSofa() {
        redSofa.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a[15]")
    public WebElement wakefitBeds;

    public void clickWakefitBeds() {
        wakefitBeds.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a[16]")
    public WebElement whiteSofa;

    public void clickWhiteSofa() {
        whiteSofa.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a[17]")
    public WebElement wakefitMattress;

    public void clickWakefitMattress() {
        wakefitMattress.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a[18]")
    public WebElement greenSofa;

    public void clickGreenSofa() {
        greenSofa.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a[19]")
    public WebElement blackSofa;

    public void clickBlackSofa() {
        blackSofa.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[12]/a[20]")
    public WebElement brownSofa;

    public void clickBrownSofa() {
        brownSofa.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a")
    public WebElement carAccessories;

    public void clickCarAccessories() {
        carAccessories.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a[2]")
    public WebElement bikeAccessories;

    public void clickBikeAccessories() {
        bikeAccessories.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a[3]")
    public WebElement carDashcams;

    public void clickCarDashcams() {
        carDashcams.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a[4]")
    public WebElement vehicleBattery;

    public void clickVehicleBattery() {
        vehicleBattery.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a[5]")
    public WebElement engineOil;

    public void clickEngineOil() {
        engineOil.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a[6]")
    public WebElement carAirFresheners;

    public void clickCarAirFresheners() {
        carAirFresheners.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a[7]")
    public WebElement shampoo;

    public void clickShampoo() {
        shampoo.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a[8]")
    public WebElement wheyProtein;

    public void clickWheyProtein() {
        wheyProtein.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a[9]")
    public WebElement homeopathy;

    public void clickHomeopathy() {
        homeopathy.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a[10]")
    public WebElement cricket;

    public void clickCricket() {
        cricket.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a[11]")
    public WebElement cycles;

    public void clickCycles() {
        cycles.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a[12]")
    public WebElement footballs;

    public void clickFootballs() {
        footballs.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a[13]")
    public WebElement treadmills;

    public void clickTreadmills() {
        treadmills.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a[14]")
    public WebElement fitnessAccessories;

    public void clickFitnessAccessories() {
        fitnessAccessories.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a[15]")
    public WebElement onlineGuitar;

    public void clickOnlineGuitar() {
        onlineGuitar.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a[16]")
    public WebElement booksStore;

    public void clickBooksStore() {
        booksStore.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a[17]")
    public WebElement musicalInstrumentStore;

    public void clickMusicalInstrumentStore() {
        musicalInstrumentStore.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a[18]")
    public WebElement energyDrinks;

    public void clickEnergyDrinks() {
        energyDrinks.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a[19]")
    public WebElement milkDrinkMixes;

    public void clickMilkDrinkMixes() {
        milkDrinkMixes.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div/div[13]/a[20]")
    public WebElement proteinSupplements;

    public void clickProteinSupplements() {
        proteinSupplements.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a")
    public WebElement smartphones;

    public void clickSmartphones() {
        smartphones.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[2]")
    public WebElement backCovers;

    public void clickBackCovers() {
        backCovers.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[3]")
    public WebElement earbuds;

    public void clickEarbuds() {
        earbuds.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[4]")
    public WebElement smartwatches;

    public void clickSmartwatches() {
        smartwatches.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[5]")
    public WebElement fitnessBands;

    public void clickFitnessBands() {
        fitnessBands.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[6]")
    public WebElement laptops;

    public void clickLaptops() {
        laptops.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[7]")
    public WebElement gamingLaptops;

    public void clickGamingLaptops() {
        gamingLaptops.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[8]")
    public WebElement bluetoothSpeakers;

    public void clickBluetoothSpeakers() {
        bluetoothSpeakers.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[9]")
    public WebElement headphones;

    public void clickHeadphones() {
        headphones.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[10]")
    public WebElement digitalCameras;

    public void clickDigitalCameras() {
        digitalCameras.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[11]")
    public WebElement homeTheatreSystems;

    public void clickHomeTheatreSystems() {
        homeTheatreSystems.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[12]")
    public WebElement refrigerators;

    public void clickRefrigerators() {
        refrigerators.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[13]")
    public WebElement washingMachines;

    public void clickWashingMachines() {
        washingMachines.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[14]")
    public WebElement airConditioners;

    public void clickAirConditioners() {
        airConditioners.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[15]")
    public WebElement waterPurifiers;

    public void clickWaterPurifiers() {
        waterPurifiers.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[16]")
    public WebElement mixerGrinders;

    public void clickMixerGrinders() {
        mixerGrinders.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[17]")
    public WebElement electricKettles;

    public void clickElectricKettles() {
        electricKettles.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[18]")
    public WebElement coffeeMakers;

    public void clickCoffeeMakers() {
        coffeeMakers.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[19]")
    public WebElement irons;

    public void clickIrons() {
        irons.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[20]")
    public WebElement airPurifiers;

    public void clickAirPurifiers() {
        airPurifiers.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[21]")
    public WebElement handbags;

    public void clickHandbags() {
        handbags.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[22]")
    public WebElement watches;

    public void clickWatches() {
        watches.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[23]")
    public WebElement sunglasses;

    public void clickSunglasses() {
        sunglasses.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[24]")
    public WebElement makeup;

    public void clickMakeup() {
        makeup.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[25]")
    public WebElement haircare;

    public void clickHaircare() {
        haircare.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[26]")
    public WebElement fragrances;

    public void clickFragrances() {
        fragrances.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[27]")
    public WebElement homeLighting;

    public void clickHomeLighting() {
        homeLighting.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[28]")
    public WebElement homeDecor;

    public void clickHomeDecor() {
        homeDecor.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[29]")
    public WebElement curtains;

    public void clickCurtains() {
        curtains.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[30]")
    public WebElement wallPaintings;

    public void clickWallPaintings() {
        wallPaintings.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[31]")
    public WebElement photoFrames;

    public void clickPhotoFrames() {
        photoFrames.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[32]")
    public WebElement sofaSets;

    public void clickSofaSets() {
        sofaSets.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[33]")
    public WebElement cupboards;

    public void clickCupboards() {
        cupboards.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[34]")
    public WebElement modularKitchen;

    public void clickModularKitchen() {
        modularKitchen.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[35]")
    public WebElement mandir;

    public void clickMandir() {
        mandir.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[36]")
    public WebElement mattress;

    public void clickMattress() {
        mattress.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[37]")
    public WebElement householdSupplies;

    public void clickHouseholdSupplies() {
        householdSupplies.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[38]")
    public WebElement diapers;

    public void clickDiapers() {
        diapers.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[39]")
    public WebElement toys;

    public void clickToys() {
        toys.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[40]")
    public WebElement scooters;

    public void clickScooters() {
        scooters.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[41]")
    public WebElement motorcycles;

    public void clickMotorcycles() {
        motorcycles.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[42]")
    public WebElement electricVehicles;

    public void clickElectricVehicles() {
        electricVehicles.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[43]")
    public WebElement cycling;

    public void clickCycling() {
        cycling.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[44]")
    public WebElement musicalInstruments;

    public void clickMusicalInstruments() {
        musicalInstruments.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[45]")
    public WebElement giftCards;

    public void clickGiftCards() {
        giftCards.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[46]")
    public WebElement superCoins;

    public void clickSuperCoins() {
        superCoins.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[47]")
    public WebElement flipkartPlus;

    public void clickFlipkartPlus() {
        flipkartPlus.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[48]")
    public WebElement flipkartFlights;

    public void clickFlipkartFlights() {
        flipkartFlights.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[49]")
    public WebElement flipkartMinutes;

    public void clickFlipkartMinutes() {
        flipkartMinutes.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[50]")
    public WebElement sellOldPhones;

    public void clickSellOldPhones() {
        sellOldPhones.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[51]")
    public WebElement flipkartExchangeStore;

    public void clickFlipkartExchangeStore() {
        flipkartExchangeStore.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[52]")
    public WebElement flipkartKilos;

    public void clickFlipkartKilos() {
        flipkartKilos.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[2]/div/div/a[53]")
    public WebElement flipkartOffers;

    public void clickFlipkartOffers() {
        flipkartOffers.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div/a")
    public WebElement contactUs;

    public void clickContactUs() {
        contactUs.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div/a[2]")
    public WebElement aboutUs;

    public void clickAboutUs() {
        aboutUs.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div/a[3]")
    public WebElement careers;

    public void clickCareers() {
        careers.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div/a[4]")
    public WebElement flipkartStories;

    public void clickFlipkartStories() {
        flipkartStories.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div/a[5]")
    public WebElement press;

    public void clickPress() {
        press.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div/a[6]")
    public WebElement corporateInformation;

    public void clickCorporateInformation() {
        corporateInformation.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[2]/a")
    public WebElement myntra;

    public void clickMyntra() {
        myntra.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[2]/a[2]")
    public WebElement cleartrip;

    public void clickCleartrip() {
        cleartrip.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[2]/a[3]")
    public WebElement shopsy;

    public void clickShopsy() {
        shopsy.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[3]/a")
    public WebElement payments;

    public void clickPayments() {
        payments.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[3]/a[2]")
    public WebElement shipping;

    public void clickShipping() {
        shipping.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[3]/a[3]")
    public WebElement cancellationReturns;

    public void clickCancellationReturns() {
        cancellationReturns.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[3]/a[4]")
    public WebElement fAQ;

    public void clickFAQ() {
        fAQ.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[4]/a")
    public WebElement cancellationReturns;

    public void clickCancellationReturns() {
        cancellationReturns.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[4]/a[2]")
    public WebElement termsOfUse;

    public void clickTermsOfUse() {
        termsOfUse.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[4]/a[3]")
    public WebElement security;

    public void clickSecurity() {
        security.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[4]/a[4]")
    public WebElement privacy;

    public void clickPrivacy() {
        privacy.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[4]/a[5]")
    public WebElement sitemap;

    public void clickSitemap() {
        sitemap.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[4]/a[6]")
    public WebElement grievanceRedressal;

    public void clickGrievanceRedressal() {
        grievanceRedressal.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[4]/a[7]")
    public WebElement ePRCompliance;

    public void clickEPRCompliance() {
        ePRCompliance.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[4]/a[8]")
    public WebElement fSSAIFoodSafetyConnectApp;

    public void clickFSSAIFoodSafetyConnectApp() {
        fSSAIFoodSafetyConnectApp.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[5]/div[4]/div/a")
    public WebElement facebook;

    public void clickFacebook() {
        facebook.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[5]/div[4]/div[2]/a")
    public WebElement twitter;

    public void clickTwitter() {
        twitter.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[5]/div[4]/div[3]/a")
    public WebElement youTube;

    public void clickYouTube() {
        youTube.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[5]/div[4]/div[4]/a")
    public WebElement instagram;

    public void clickInstagram() {
        instagram.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[6]/div[2]/p[9]/a")
    public WebElement 04445614700;

    public void click04445614700() {
        04445614700.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div/div[6]/div[2]/p[9]/a[2]")
    public WebElement 04467415800;

    public void click04467415800() {
        04467415800.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div[2]/div/a")
    public WebElement becomeASeller;

    public void clickBecomeASeller() {
        becomeASeller.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div[2]/div[2]/a")
    public WebElement advertise;

    public void clickAdvertise() {
        advertise.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div[2]/div[3]/a")
    public WebElement giftCards;

    public void clickGiftCards() {
        giftCards.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/footer/div/div[3]/div[2]/div[4]/a")
    public WebElement helpCenter;

    public void clickHelpCenter() {
        helpCenter.click();
    }

}
