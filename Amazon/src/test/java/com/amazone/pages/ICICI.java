package com.amazone.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ICICI {

    WebDriver driver;
    WebDriverWait wait;

    public ICICI(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "a.brand")
    public WebElement iCICIBank;

    @FindBy(css = "a.ipal-icon")
    public WebElement askIPal;

    @FindBy(xpath = "/header/div[2]/div/nav[3]/ul/li[3]/a")
    public WebElement saveItems;

    @FindBy(id = "login")
    public WebElement login;

    @FindBy(css = "button.ham-icon")
    public WebElement openHamburgerMenu;

    @FindBy(css = "a.hero-cards--item")
    public WebElement accountsAccounts;

    @FindBy(css = "button.hero-cards--item")
    public WebElement cardsCards;

    @FindBy(xpath = "/div[3]/ul/li[6]/div/div/div/a[2]")
    public WebElement getSupport;

    @FindBy(css = "a.button-cta")
    public WebElement aPPLY;

    @FindBy(css = "a.hero-carousel--slide")
    public WebElement a;

    @FindBy(css = "a.cmp-regular")
    public WebElement trackApplications;

    @FindBy(css = "button.button-btn")
    public WebElement personalPersonal;

    @FindBy(css = "input.range__slider_range__input")
    public WebElement loanAmountSlider;

    @FindBy(css = "button.point")
    public WebElement elem;

    @FindBy(css = "input.range__slider-value")
    public WebElement loanAmount;

    @FindBy(css = "a.button-btn")
    public WebElement dETAILS1;

    @FindBy(xpath = "/*[@id='choose-your-credit-card']/div/div[2]/ul/li/div/a")
    public WebElement a2;

    @FindBy(xpath = "/div/div[2]/ul/li/div[2]/div/a")
    public WebElement sapphiro;

    @FindBy(css = "button.icon__list")
    public WebElement save;

    @FindBy(css = "button.more-overlay")
    public WebElement more;

    @FindBy(xpath = "/*[@id='choose-your-credit-card']/div/div[2]/ul/li[2]/div/a")
    public WebElement a3;

    @FindBy(xpath = "/div/div[2]/ul/li[3]/div[2]/div/a")
    public WebElement coral;

    @FindBy(css = "button.manage-button")
    public WebElement knowMore;

    @FindBy(css = "button.accept-button")
    public WebElement oK;

    @FindBy(xpath = "/div[2]/div/div/footer/div/div/a")
    public WebElement iCICIFooterLogo;

    @FindBy(id = "dropdown-modal")
    public WebElement iCICIBankCountry;

    @FindBy(css = "a.footer-heading")
    public WebElement cONTACTUS;

    @FindBy(xpath = "//*[@id='footer-sec-1']/ul/li[4]/a")
    public WebElement formCenter;

    @FindBy(xpath = "//*[@id='footer-sec-1']/ul/li[6]/a")
    public WebElement reportSuspiciousActivities;

    @FindBy(xpath = "//*[@id='footer-sec-1']/ul/li[7]/a")
    public WebElement complaintsAndGrievance;

    @FindBy(xpath = "//*[@id='footer-sec-1']/ul/li[8]/a")
    public WebElement complaintForm;

    @FindBy(xpath = "//*[@id='footer-sec-1']/ul/li[9]/a")
    public WebElement centralKnowYour;

    @FindBy(xpath = "//*[@id='footer-sec-1']/ul/li[11]/a")
    public WebElement listOfUnclaimed;

    @FindBy(xpath = "//*[@id='footer-sec-1']/ul/li[12]/a")
    public WebElement inoperativeDormantAccounts;

    @FindBy(xpath = "//*[@id='footer-sec-2']/ul/li[2]/a")
    public WebElement iCICILombardGeneral;

    @FindBy(xpath = "//*[@id='footer-sec-2']/ul/li[5]/a")
    public WebElement iCICIVenture;

    @FindBy(xpath = "//*[@id='footer-sec-2']/ul/li[7]/a")
    public WebElement iCICISecuritiesPrimary;

    @FindBy(xpath = "//*[@id='footer-sec-2']/ul/li[9]/a")
    public WebElement iCICIInvestmentManagement;

    @FindBy(xpath = "//*[@id='footer-sec-3']/ul/li/a")
    public WebElement safeBanking;

    @FindBy(xpath = "//*[@id='footer-sec-3']/ul/li[4]/a")
    public WebElement rBIKehtaHai;

    @FindBy(xpath = "//*[@id='footer-sec-3']/ul/li[6]/a")
    public WebElement customerLiteratureOn;

    @FindBy(xpath = "//*[@id='footer-sec-3']/ul/li[8]/a")
    public WebElement rBIUDGAMPortalUnclaimed;

    @FindBy(css = "button.chvron-down-orange")
    public WebElement vIEWOTHERLINKS;

    @FindBy(xpath = "/footer/div[3]/div/div/ul/li/a")
    public WebElement iOSLinkTo;

    @FindBy(xpath = "/footer/div[3]/div/div/ul/li[2]/a")
    public WebElement androidLinkTo;

    @FindBy(xpath = "/footer/div[3]/div[2]/div/ul/li[2]/a")
    public WebElement connectOnLinked;

    @FindBy(xpath = "/footer/div[3]/div[2]/div/ul/li[3]/a")
    public WebElement connectOnTwitter;

    @FindBy(xpath = "/div/footer/div[4]/div/ul/li/a")
    public WebElement sitemap;

    @FindBy(xpath = "/div/footer/div[4]/div/ul/li[4]/a")
    public WebElement privacyPolicy;

    @FindBy(xpath = "/div/footer/div[4]/div/ul/li[5]/a")
    public WebElement codeOfCommitment;

    public void clickICICIBank() {
        wait.until(ExpectedConditions.elementToBeClickable(iCICIBank)).click();
    }

    public void clickAskIPal() {
        wait.until(ExpectedConditions.elementToBeClickable(askIPal)).click();
    }

    public void clickSaveItems() {
        wait.until(ExpectedConditions.elementToBeClickable(saveItems)).click();
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(login)).click();
    }

    public void clickOpenHamburgerMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(openHamburgerMenu)).click();
    }

    public void clickAccountsAccounts() {
        wait.until(ExpectedConditions.elementToBeClickable(accountsAccounts)).click();
    }

    public void clickCardsCards() {
        wait.until(ExpectedConditions.elementToBeClickable(cardsCards)).click();
    }

    public void clickGetSupport() {
        wait.until(ExpectedConditions.elementToBeClickable(getSupport)).click();
    }

    public void clickAPPLY() {
        wait.until(ExpectedConditions.elementToBeClickable(aPPLY)).click();
    }

    public void clickA() {
        wait.until(ExpectedConditions.elementToBeClickable(a)).click();
    }

    public void clickTrackApplications() {
        wait.until(ExpectedConditions.elementToBeClickable(trackApplications)).click();
    }

    public void clickPersonalPersonal() {
        wait.until(ExpectedConditions.elementToBeClickable(personalPersonal)).click();
    }

    public void clickLoanAmountSlider() {
        wait.until(ExpectedConditions.elementToBeClickable(loanAmountSlider)).click();
    }

    public void clickElem() {
        wait.until(ExpectedConditions.elementToBeClickable(elem)).click();
    }

    public void clickLoanAmount() {
        wait.until(ExpectedConditions.elementToBeClickable(loanAmount)).click();
    }

    public void clickDETAILS1() {
        wait.until(ExpectedConditions.elementToBeClickable(dETAILS1)).click();
    }

    public void clickA2() {
        wait.until(ExpectedConditions.elementToBeClickable(a2)).click();
    }

    public void clickSapphiro() {
        wait.until(ExpectedConditions.elementToBeClickable(sapphiro)).click();
    }

    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(save)).click();
    }

    public void clickMore() {
        wait.until(ExpectedConditions.elementToBeClickable(more)).click();
    }

    public void clickA3() {
        wait.until(ExpectedConditions.elementToBeClickable(a3)).click();
    }

    public void clickCoral() {
        wait.until(ExpectedConditions.elementToBeClickable(coral)).click();
    }

    public void clickKnowMore() {
        wait.until(ExpectedConditions.elementToBeClickable(knowMore)).click();
    }

    public void clickOK() {
        wait.until(ExpectedConditions.elementToBeClickable(oK)).click();
    }

    public void clickICICIFooterLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(iCICIFooterLogo)).click();
    }

    public void clickICICIBankCountry() {
        wait.until(ExpectedConditions.elementToBeClickable(iCICIBankCountry)).click();
    }

    public void selectFromICICIBankCountry(String value) {
        new Select(iCICIBankCountry).selectByVisibleText(value);
    }

    public void clickCONTACTUS() {
        wait.until(ExpectedConditions.elementToBeClickable(cONTACTUS)).click();
    }

    public void clickFormCenter() {
        wait.until(ExpectedConditions.elementToBeClickable(formCenter)).click();
    }

    public void clickReportSuspiciousActivities() {
        wait.until(ExpectedConditions.elementToBeClickable(reportSuspiciousActivities)).click();
    }

    public void clickComplaintsAndGrievance() {
        wait.until(ExpectedConditions.elementToBeClickable(complaintsAndGrievance)).click();
    }

    public void clickComplaintForm() {
        wait.until(ExpectedConditions.elementToBeClickable(complaintForm)).click();
    }

    public void clickCentralKnowYour() {
        wait.until(ExpectedConditions.elementToBeClickable(centralKnowYour)).click();
    }

    public void clickListOfUnclaimed() {
        wait.until(ExpectedConditions.elementToBeClickable(listOfUnclaimed)).click();
    }

    public void clickInoperativeDormantAccounts() {
        wait.until(ExpectedConditions.elementToBeClickable(inoperativeDormantAccounts)).click();
    }

    public void clickICICILombardGeneral() {
        wait.until(ExpectedConditions.elementToBeClickable(iCICILombardGeneral)).click();
    }

    public void clickICICIVenture() {
        wait.until(ExpectedConditions.elementToBeClickable(iCICIVenture)).click();
    }

    public void clickICICISecuritiesPrimary() {
        wait.until(ExpectedConditions.elementToBeClickable(iCICISecuritiesPrimary)).click();
    }

    public void clickICICIInvestmentManagement() {
        wait.until(ExpectedConditions.elementToBeClickable(iCICIInvestmentManagement)).click();
    }

    public void clickSafeBanking() {
        wait.until(ExpectedConditions.elementToBeClickable(safeBanking)).click();
    }

    public void clickRBIKehtaHai() {
        wait.until(ExpectedConditions.elementToBeClickable(rBIKehtaHai)).click();
    }

    public void clickCustomerLiteratureOn() {
        wait.until(ExpectedConditions.elementToBeClickable(customerLiteratureOn)).click();
    }

    public void clickRBIUDGAMPortalUnclaimed() {
        wait.until(ExpectedConditions.elementToBeClickable(rBIUDGAMPortalUnclaimed)).click();
    }

    public void clickVIEWOTHERLINKS() {
        wait.until(ExpectedConditions.elementToBeClickable(vIEWOTHERLINKS)).click();
    }

    public void clickIOSLinkTo() {
        wait.until(ExpectedConditions.elementToBeClickable(iOSLinkTo)).click();
    }

    public void clickAndroidLinkTo() {
        wait.until(ExpectedConditions.elementToBeClickable(androidLinkTo)).click();
    }

    public void clickConnectOnLinked() {
        wait.until(ExpectedConditions.elementToBeClickable(connectOnLinked)).click();
    }

    public void clickConnectOnTwitter() {
        wait.until(ExpectedConditions.elementToBeClickable(connectOnTwitter)).click();
    }

    public void clickSitemap() {
        wait.until(ExpectedConditions.elementToBeClickable(sitemap)).click();
    }

    public void clickPrivacyPolicy() {
        wait.until(ExpectedConditions.elementToBeClickable(privacyPolicy)).click();
    }

    public void clickCodeOfCommitment() {
        wait.until(ExpectedConditions.elementToBeClickable(codeOfCommitment)).click();
    }

}
