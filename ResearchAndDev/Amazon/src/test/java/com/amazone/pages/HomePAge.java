package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePAge {

    WebDriver driver;

    public HomePAge(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="nav-top")
    public WebElement element1;

    public void clickElement1() {
        element1.click();
    }

    @FindBy(id="nav-assist-skip-to-main-content")
    public WebElement element2;

    public void clickElement2() {
        element2.click();
    }

    @FindBy(id="nav-assist-search")
    public WebElement element3;

    public void clickElement3() {
        element3.click();
    }

    @FindBy(id="nav-assist-cart")
    public WebElement element4;

    public void clickElement4() {
        element4.click();
    }

    @FindBy(id="nav-assist-home")
    public WebElement element5;

    public void clickElement5() {
        element5.click();
    }

    @FindBy(id="nav-assist-your-orders")
    public WebElement element6;

    public void clickElement6() {
        element6.click();
    }

    @FindBy(id="nav-assist-show-shortcuts")
    public WebElement element7;

    public void clickElement7() {
        element7.click();
    }

    @FindBy(id="nav-logo-sprites")
    public WebElement element8;

    public void clickElement8() {
        element8.click();
    }

    @FindBy(id="nav-global-location-popover-link")
    public WebElement element9;

    public void clickElement9() {
        element9.click();
    }

    @FindBy(id="unifiedLocation1ClickAddress")
    public WebElement element10;

    public void typeIntoElement10(String text) {
        element10.sendKeys(text);
    }

    @FindBy(id="ubbShipTo")
    public WebElement element11;

    public void typeIntoElement11(String text) {
        element11.sendKeys(text);
    }

    @FindBy(id="glowValidationToken")
    public WebElement element12;

    public void typeIntoElement12(String text) {
        element12.sendKeys(text);
    }

    @FindBy(id="glowDestinationType")
    public WebElement element13;

    public void typeIntoElement13(String text) {
        element13.sendKeys(text);
    }

    @FindBy(id="searchDropdownBox")
    public WebElement element14;

    public void selectFromElement14(String value) {
        new Select(element14).selectByVisibleText(value);
    }

    @FindBy(id="twotabsearchtextbox")
    public WebElement element15;

    public void typeIntoElement15(String text) {
        element15.sendKeys(text);
    }

    @FindBy(id="nav-search-submit-button")
    public WebElement element16;

    public void typeIntoElement16(String text) {
        element16.sendKeys(text);
    }

    @FindBy(xpath="/html/body/div/header/div/div/div[3]/div/div/a")
    public WebElement element17;

    public void clickElement17() {
        element17.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div/div[3]/div/div/button")
    public WebElement element18;

    public void clickElement18() {
        element18.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div/div[3]/div/div[2]/a")
    public WebElement element19;

    public void clickElement19() {
        element19.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div/div[3]/div/div[2]/button")
    public WebElement element20;

    public void clickElement20() {
        element20.click();
    }

    @FindBy(id="nav-orders")
    public WebElement element21;

    public void clickElement21() {
        element21.click();
    }

    @FindBy(id="nav-cart")
    public WebElement element22;

    public void clickElement22() {
        element22.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[3]/div[2]/div[2]/div/div/div/a")
    public WebElement element23;

    public void clickElement23() {
        element23.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[3]/div[2]/div[2]/div/div/div/div/a")
    public WebElement element24;

    public void clickElement24() {
        element24.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[3]/div[2]/div[2]/div/div[2]/ul/li/a")
    public WebElement element25;

    public void clickElement25() {
        element25.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[3]/div[2]/div[2]/div/div[2]/ul/li[2]/a")
    public WebElement element26;

    public void clickElement26() {
        element26.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[3]/div[2]/div[2]/div/div[2]/ul/li[3]/a")
    public WebElement element27;

    public void clickElement27() {
        element27.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[3]/div[2]/div[2]/div/div[2]/ul/li[4]/a")
    public WebElement element28;

    public void clickElement28() {
        element28.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[3]/div[2]/div[2]/div/div[2]/ul/li[5]/a")
    public WebElement element29;

    public void clickElement29() {
        element29.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[3]/div[2]/div[2]/div/div[3]/ul/li/a")
    public WebElement element30;

    public void clickElement30() {
        element30.click();
    }

    @FindBy(id="nav_prefetch_yourorders")
    public WebElement element31;

    public void clickElement31() {
        element31.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[3]/div[2]/div[2]/div/div[3]/ul/li[3]/a")
    public WebElement element32;

    public void clickElement32() {
        element32.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[3]/div[2]/div[2]/div/div[3]/ul/li[4]/a")
    public WebElement element33;

    public void clickElement33() {
        element33.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[3]/div[2]/div[2]/div/div[3]/ul/li[5]/a")
    public WebElement element34;

    public void clickElement34() {
        element34.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[3]/div[2]/div[2]/div/div[3]/ul/li[6]/a")
    public WebElement element35;

    public void clickElement35() {
        element35.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[3]/div[2]/div[2]/div/div[3]/ul/li[7]/a")
    public WebElement element36;

    public void clickElement36() {
        element36.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[3]/div[2]/div[2]/div/div[3]/ul/li[8]/a")
    public WebElement element37;

    public void clickElement37() {
        element37.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[3]/div[2]/div[2]/div/div[3]/ul/li[9]/a")
    public WebElement element38;

    public void clickElement38() {
        element38.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[3]/div[2]/div[2]/div/div[3]/ul/li[10]/a")
    public WebElement element39;

    public void clickElement39() {
        element39.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[3]/div[2]/div[2]/div/div[3]/ul/li[11]/a")
    public WebElement element40;

    public void clickElement40() {
        element40.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[3]/div[2]/div[2]/div/div[3]/ul/li[12]/a")
    public WebElement element41;

    public void clickElement41() {
        element41.click();
    }

    @FindBy(id="nav-hamburger-menu")
    public WebElement element42;

    public void clickElement42() {
        element42.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li/div/a")
    public WebElement element43;

    public void clickElement43() {
        element43.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li/div/button")
    public WebElement element44;

    public void clickElement44() {
        element44.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[2]/div/a")
    public WebElement element45;

    public void clickElement45() {
        element45.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[3]/div/a")
    public WebElement element46;

    public void clickElement46() {
        element46.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[4]/div/a")
    public WebElement element47;

    public void clickElement47() {
        element47.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[5]/div/a")
    public WebElement element48;

    public void clickElement48() {
        element48.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[6]/div/a")
    public WebElement element49;

    public void clickElement49() {
        element49.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[7]/div/a")
    public WebElement element50;

    public void clickElement50() {
        element50.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[8]/div/a")
    public WebElement element51;

    public void clickElement51() {
        element51.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[8]/div/button")
    public WebElement element52;

    public void clickElement52() {
        element52.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[9]/div/a")
    public WebElement element53;

    public void clickElement53() {
        element53.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[10]/div/a")
    public WebElement element54;

    public void clickElement54() {
        element54.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[11]/div/a")
    public WebElement element55;

    public void clickElement55() {
        element55.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[12]/div/a")
    public WebElement element56;

    public void clickElement56() {
        element56.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[13]/div/a")
    public WebElement element57;

    public void clickElement57() {
        element57.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[14]/div/a")
    public WebElement element58;

    public void clickElement58() {
        element58.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[15]/div/a")
    public WebElement element59;

    public void clickElement59() {
        element59.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[16]/div/a")
    public WebElement element60;

    public void clickElement60() {
        element60.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[17]/div/a")
    public WebElement element61;

    public void clickElement61() {
        element61.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[18]/div/a")
    public WebElement element62;

    public void clickElement62() {
        element62.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[19]/div/a")
    public WebElement element63;

    public void clickElement63() {
        element63.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[20]/div/a")
    public WebElement element64;

    public void clickElement64() {
        element64.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[21]/div/a")
    public WebElement element65;

    public void clickElement65() {
        element65.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[22]/div/a")
    public WebElement element66;

    public void clickElement66() {
        element66.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[23]/div/a")
    public WebElement element67;

    public void clickElement67() {
        element67.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[24]/div/a")
    public WebElement element68;

    public void clickElement68() {
        element68.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[25]/div/a")
    public WebElement element69;

    public void clickElement69() {
        element69.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[26]/div/a")
    public WebElement element70;

    public void clickElement70() {
        element70.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[27]/div/a")
    public WebElement element71;

    public void clickElement71() {
        element71.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[28]/div/a")
    public WebElement element72;

    public void clickElement72() {
        element72.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[29]/div/a")
    public WebElement element73;

    public void clickElement73() {
        element73.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[30]/div/a")
    public WebElement element74;

    public void clickElement74() {
        element74.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[31]/div/a")
    public WebElement element75;

    public void clickElement75() {
        element75.click();
    }

    @FindBy(xpath="/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[32]/div/a")
    public WebElement element76;

    public void clickElement76() {
        element76.click();
    }

    @FindBy(id="skippedLink")
    public WebElement element77;

    public void clickElement77() {
        element77.click();
    }

    @FindBy(name="top")
    public WebElement element78;

    public void clickElement78() {
        element78.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/input")
    public WebElement element79;

    public void typeIntoElement79(String text) {
        element79.sendKeys(text);
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div/a")
    public WebElement element80;

    public void clickElement80() {
        element80.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div[2]/div/ol/li/div/div/a")
    public WebElement element81;

    public void clickElement81() {
        element81.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div[2]/div/ol/li[2]/div/div/a")
    public WebElement element82;

    public void clickElement82() {
        element82.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div[2]/div/ol/li[3]/div/div/a")
    public WebElement element83;

    public void clickElement83() {
        element83.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div[2]/div/ol/li[4]/div/div/a")
    public WebElement element84;

    public void clickElement84() {
        element84.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div[2]/div/ol/li[5]/div/div/a")
    public WebElement element85;

    public void clickElement85() {
        element85.click();
    }

    @FindBy(xpath="/html/body/div/div/div/div/div/div/div/div[3]/a")
    public WebElement element86;

    public void clickElement86() {
        element86.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div/div/div[2]/div/div/a")
    public WebElement element87;

    public void clickElement87() {
        element87.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div/div/div[2]/div/div[2]/a")
    public WebElement element88;

    public void clickElement88() {
        element88.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div/div/div[2]/div[2]/div/a")
    public WebElement element89;

    public void clickElement89() {
        element89.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div/div/div[2]/div[2]/div[2]/a")
    public WebElement element90;

    public void clickElement90() {
        element90.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div/div/div[3]/a")
    public WebElement element91;

    public void clickElement91() {
        element91.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[2]/div/div[2]/div/div/a")
    public WebElement element92;

    public void clickElement92() {
        element92.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[2]/div/div[2]/div/div[2]/a")
    public WebElement element93;

    public void clickElement93() {
        element93.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[2]/div/div[2]/div[2]/div/a")
    public WebElement element94;

    public void clickElement94() {
        element94.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[2]/div/div[2]/div[2]/div[2]/a")
    public WebElement element95;

    public void clickElement95() {
        element95.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[2]/div/div[3]/a")
    public WebElement element96;

    public void clickElement96() {
        element96.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[3]/div/div[2]/div/div/a")
    public WebElement element97;

    public void clickElement97() {
        element97.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[3]/div/div[2]/div/div[2]/a")
    public WebElement element98;

    public void clickElement98() {
        element98.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[3]/div/div[2]/div[2]/div/a")
    public WebElement element99;

    public void clickElement99() {
        element99.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[3]/div/div[2]/div[2]/div[2]/a")
    public WebElement element100;

    public void clickElement100() {
        element100.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[3]/div/div[3]/a")
    public WebElement element101;

    public void clickElement101() {
        element101.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[4]/div/div[2]/div/div/a")
    public WebElement element102;

    public void clickElement102() {
        element102.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[4]/div/div[2]/div/div[2]/a")
    public WebElement element103;

    public void clickElement103() {
        element103.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[4]/div/div[2]/div[2]/div/a")
    public WebElement element104;

    public void clickElement104() {
        element104.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[4]/div/div[2]/div[2]/div[2]/a")
    public WebElement element105;

    public void clickElement105() {
        element105.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[4]/div/div[3]/a")
    public WebElement element106;

    public void clickElement106() {
        element106.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[5]/div/div[2]/div/div/a")
    public WebElement element107;

    public void clickElement107() {
        element107.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[5]/div/div[2]/div/div[2]/a")
    public WebElement element108;

    public void clickElement108() {
        element108.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[5]/div/div[2]/div[2]/div/a")
    public WebElement element109;

    public void clickElement109() {
        element109.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[5]/div/div[2]/div[2]/div[2]/a")
    public WebElement element110;

    public void clickElement110() {
        element110.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[5]/div/div[3]/a")
    public WebElement element111;

    public void clickElement111() {
        element111.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[6]/div/div[2]/div/div/a")
    public WebElement element112;

    public void clickElement112() {
        element112.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[6]/div/div[2]/div/div[2]/a")
    public WebElement element113;

    public void clickElement113() {
        element113.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[6]/div/div[2]/div[2]/div/a")
    public WebElement element114;

    public void clickElement114() {
        element114.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[6]/div/div[2]/div[2]/div[2]/a")
    public WebElement element115;

    public void clickElement115() {
        element115.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[6]/div/div[3]/a")
    public WebElement element116;

    public void clickElement116() {
        element116.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[7]/div/div[2]/div/div/a")
    public WebElement element117;

    public void clickElement117() {
        element117.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[7]/div/div[2]/div/div[2]/a")
    public WebElement element118;

    public void clickElement118() {
        element118.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[7]/div/div[2]/div[2]/div/a")
    public WebElement element119;

    public void clickElement119() {
        element119.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[7]/div/div[2]/div[2]/div[2]/a")
    public WebElement element120;

    public void clickElement120() {
        element120.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[7]/div/div[3]/a")
    public WebElement element121;

    public void clickElement121() {
        element121.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[8]/div/div[2]/div/div/a")
    public WebElement element122;

    public void clickElement122() {
        element122.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[8]/div/div[2]/div/div[2]/a")
    public WebElement element123;

    public void clickElement123() {
        element123.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[8]/div/div[2]/div[2]/div/a")
    public WebElement element124;

    public void clickElement124() {
        element124.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[8]/div/div[2]/div[2]/div[2]/a")
    public WebElement element125;

    public void clickElement125() {
        element125.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div/div[8]/div/div[3]/a")
    public WebElement element126;

    public void clickElement126() {
        element126.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li/span/a")
    public WebElement element127;

    public void clickElement127() {
        element127.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[2]/span/a")
    public WebElement element128;

    public void clickElement128() {
        element128.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[3]/span/a")
    public WebElement element129;

    public void clickElement129() {
        element129.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[4]/span/a")
    public WebElement element130;

    public void clickElement130() {
        element130.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[5]/span/a")
    public WebElement element131;

    public void clickElement131() {
        element131.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[6]/span/a")
    public WebElement element132;

    public void clickElement132() {
        element132.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[7]/span/a")
    public WebElement element133;

    public void clickElement133() {
        element133.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[8]/span/a")
    public WebElement element134;

    public void clickElement134() {
        element134.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[9]/span/a")
    public WebElement element135;

    public void clickElement135() {
        element135.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[10]/span/a")
    public WebElement element136;

    public void clickElement136() {
        element136.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[11]/span/a")
    public WebElement element137;

    public void clickElement137() {
        element137.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[12]/span/a")
    public WebElement element138;

    public void clickElement138() {
        element138.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[13]/span/a")
    public WebElement element139;

    public void clickElement139() {
        element139.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[14]/span/a")
    public WebElement element140;

    public void clickElement140() {
        element140.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[15]/span/a")
    public WebElement element141;

    public void clickElement141() {
        element141.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[16]/span/a")
    public WebElement element142;

    public void clickElement142() {
        element142.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[17]/span/a")
    public WebElement element143;

    public void clickElement143() {
        element143.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[18]/span/a")
    public WebElement element144;

    public void clickElement144() {
        element144.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[19]/span/a")
    public WebElement element145;

    public void clickElement145() {
        element145.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[20]/span/a")
    public WebElement element146;

    public void clickElement146() {
        element146.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[21]/span/a")
    public WebElement element147;

    public void clickElement147() {
        element147.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[22]/span/a")
    public WebElement element148;

    public void clickElement148() {
        element148.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[23]/span/a")
    public WebElement element149;

    public void clickElement149() {
        element149.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[24]/span/a")
    public WebElement element150;

    public void clickElement150() {
        element150.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[25]/span/a")
    public WebElement element151;

    public void clickElement151() {
        element151.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/div/ul/li[26]/span/a")
    public WebElement element152;

    public void clickElement152() {
        element152.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/a")
    public WebElement element153;

    public void clickElement153() {
        element153.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div/div/div/div[2]/a[2]")
    public WebElement element154;

    public void clickElement154() {
        element154.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div/span/a")
    public WebElement element155;

    public void clickElement155() {
        element155.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li/span/a")
    public WebElement element156;

    public void clickElement156() {
        element156.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[2]/span/a")
    public WebElement element157;

    public void clickElement157() {
        element157.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[3]/span/a")
    public WebElement element158;

    public void clickElement158() {
        element158.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[4]/span/a")
    public WebElement element159;

    public void clickElement159() {
        element159.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[5]/span/a")
    public WebElement element160;

    public void clickElement160() {
        element160.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[6]/span/a")
    public WebElement element161;

    public void clickElement161() {
        element161.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[7]/span/a")
    public WebElement element162;

    public void clickElement162() {
        element162.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[8]/span/a")
    public WebElement element163;

    public void clickElement163() {
        element163.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[9]/span/a")
    public WebElement element164;

    public void clickElement164() {
        element164.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[10]/span/a")
    public WebElement element165;

    public void clickElement165() {
        element165.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[11]/span/a")
    public WebElement element166;

    public void clickElement166() {
        element166.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[12]/span/a")
    public WebElement element167;

    public void clickElement167() {
        element167.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[13]/span/a")
    public WebElement element168;

    public void clickElement168() {
        element168.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[14]/span/a")
    public WebElement element169;

    public void clickElement169() {
        element169.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[15]/span/a")
    public WebElement element170;

    public void clickElement170() {
        element170.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[16]/span/a")
    public WebElement element171;

    public void clickElement171() {
        element171.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[17]/span/a")
    public WebElement element172;

    public void clickElement172() {
        element172.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[18]/span/a")
    public WebElement element173;

    public void clickElement173() {
        element173.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[19]/span/a")
    public WebElement element174;

    public void clickElement174() {
        element174.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[20]/span/a")
    public WebElement element175;

    public void clickElement175() {
        element175.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[21]/span/a")
    public WebElement element176;

    public void clickElement176() {
        element176.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[22]/span/a")
    public WebElement element177;

    public void clickElement177() {
        element177.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[23]/span/a")
    public WebElement element178;

    public void clickElement178() {
        element178.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[24]/span/a")
    public WebElement element179;

    public void clickElement179() {
        element179.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[25]/span/a")
    public WebElement element180;

    public void clickElement180() {
        element180.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[26]/span/a")
    public WebElement element181;

    public void clickElement181() {
        element181.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[27]/span/a")
    public WebElement element182;

    public void clickElement182() {
        element182.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[28]/span/a")
    public WebElement element183;

    public void clickElement183() {
        element183.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[29]/span/a")
    public WebElement element184;

    public void clickElement184() {
        element184.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/div/ul/li[30]/span/a")
    public WebElement element185;

    public void clickElement185() {
        element185.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/a")
    public WebElement element186;

    public void clickElement186() {
        element186.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[2]/div/div/div[2]/a[2]")
    public WebElement element187;

    public void clickElement187() {
        element187.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[3]/div/div[2]/div/div/a")
    public WebElement element188;

    public void clickElement188() {
        element188.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[3]/div/div[2]/div/div[2]/a")
    public WebElement element189;

    public void clickElement189() {
        element189.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[3]/div/div[2]/div/div[3]/a")
    public WebElement element190;

    public void clickElement190() {
        element190.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[3]/div/div[2]/div/div[4]/a")
    public WebElement element191;

    public void clickElement191() {
        element191.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[4]/div/div[2]/div/div/a")
    public WebElement element192;

    public void clickElement192() {
        element192.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[4]/div/div[2]/div/div[2]/a")
    public WebElement element193;

    public void clickElement193() {
        element193.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[4]/div/div[2]/div/div[3]/a")
    public WebElement element194;

    public void clickElement194() {
        element194.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[4]/div/div[2]/div/div[4]/a")
    public WebElement element195;

    public void clickElement195() {
        element195.click();
    }

    @FindBy(id="a-autoid-0-announce")
    public WebElement element196;

    public void clickElement196() {
        element196.click();
    }

    @FindBy(id="a-autoid-1-announce")
    public WebElement element197;

    public void clickElement197() {
        element197.click();
    }

    @FindBy(id="a-autoid-2-announce")
    public WebElement element198;

    public void clickElement198() {
        element198.click();
    }

    @FindBy(id="a-autoid-3-announce")
    public WebElement element199;

    public void clickElement199() {
        element199.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[5]/div/div[2]/div/div/a")
    public WebElement element200;

    public void clickElement200() {
        element200.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[5]/div/div[2]/div/div[2]/a")
    public WebElement element201;

    public void clickElement201() {
        element201.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[5]/div/div[2]/div/div[3]/a")
    public WebElement element202;

    public void clickElement202() {
        element202.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[5]/div/div[2]/div/div[4]/a")
    public WebElement element203;

    public void clickElement203() {
        element203.click();
    }

    @FindBy(id="a-autoid-4-announce")
    public WebElement element204;

    public void clickElement204() {
        element204.click();
    }

    @FindBy(id="a-autoid-5-announce")
    public WebElement element205;

    public void clickElement205() {
        element205.click();
    }

    @FindBy(id="a-autoid-6-announce")
    public WebElement element206;

    public void clickElement206() {
        element206.click();
    }

    @FindBy(id="a-autoid-7-announce")
    public WebElement element207;

    public void clickElement207() {
        element207.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[6]/div/div[2]/div/div/a")
    public WebElement element208;

    public void clickElement208() {
        element208.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[6]/div/div[2]/div/div[2]/a")
    public WebElement element209;

    public void clickElement209() {
        element209.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[6]/div/div[2]/div/div[3]/a")
    public WebElement element210;

    public void clickElement210() {
        element210.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[6]/div/div[2]/div/div[4]/a")
    public WebElement element211;

    public void clickElement211() {
        element211.click();
    }

    @FindBy(id="a-autoid-8-announce")
    public WebElement element212;

    public void clickElement212() {
        element212.click();
    }

    @FindBy(id="a-autoid-9-announce")
    public WebElement element213;

    public void clickElement213() {
        element213.click();
    }

    @FindBy(id="a-autoid-10-announce")
    public WebElement element214;

    public void clickElement214() {
        element214.click();
    }

    @FindBy(id="a-autoid-11-announce")
    public WebElement element215;

    public void clickElement215() {
        element215.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div/span/a")
    public WebElement element216;

    public void clickElement216() {
        element216.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li/span/a")
    public WebElement element217;

    public void clickElement217() {
        element217.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[2]/span/a")
    public WebElement element218;

    public void clickElement218() {
        element218.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[3]/span/a")
    public WebElement element219;

    public void clickElement219() {
        element219.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[4]/span/a")
    public WebElement element220;

    public void clickElement220() {
        element220.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[5]/span/a")
    public WebElement element221;

    public void clickElement221() {
        element221.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[6]/span/a")
    public WebElement element222;

    public void clickElement222() {
        element222.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[7]/span/a")
    public WebElement element223;

    public void clickElement223() {
        element223.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[8]/span/a")
    public WebElement element224;

    public void clickElement224() {
        element224.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[9]/span/a")
    public WebElement element225;

    public void clickElement225() {
        element225.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[10]/span/a")
    public WebElement element226;

    public void clickElement226() {
        element226.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[11]/span/a")
    public WebElement element227;

    public void clickElement227() {
        element227.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[12]/span/a")
    public WebElement element228;

    public void clickElement228() {
        element228.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[13]/span/a")
    public WebElement element229;

    public void clickElement229() {
        element229.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[14]/span/a")
    public WebElement element230;

    public void clickElement230() {
        element230.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[15]/span/a")
    public WebElement element231;

    public void clickElement231() {
        element231.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[16]/span/a")
    public WebElement element232;

    public void clickElement232() {
        element232.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[17]/span/a")
    public WebElement element233;

    public void clickElement233() {
        element233.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[18]/span/a")
    public WebElement element234;

    public void clickElement234() {
        element234.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[19]/span/a")
    public WebElement element235;

    public void clickElement235() {
        element235.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[20]/span/a")
    public WebElement element236;

    public void clickElement236() {
        element236.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[21]/span/a")
    public WebElement element237;

    public void clickElement237() {
        element237.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[22]/span/a")
    public WebElement element238;

    public void clickElement238() {
        element238.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[23]/span/a")
    public WebElement element239;

    public void clickElement239() {
        element239.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[24]/span/a")
    public WebElement element240;

    public void clickElement240() {
        element240.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[25]/span/a")
    public WebElement element241;

    public void clickElement241() {
        element241.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[26]/span/a")
    public WebElement element242;

    public void clickElement242() {
        element242.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[27]/span/a")
    public WebElement element243;

    public void clickElement243() {
        element243.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[28]/span/a")
    public WebElement element244;

    public void clickElement244() {
        element244.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/div/ul/li[29]/span/a")
    public WebElement element245;

    public void clickElement245() {
        element245.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/a")
    public WebElement element246;

    public void clickElement246() {
        element246.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[7]/div/div/div[2]/a[2]")
    public WebElement element247;

    public void clickElement247() {
        element247.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div/span/a")
    public WebElement element248;

    public void clickElement248() {
        element248.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li/span/a")
    public WebElement element249;

    public void clickElement249() {
        element249.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[2]/span/a")
    public WebElement element250;

    public void clickElement250() {
        element250.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[3]/span/a")
    public WebElement element251;

    public void clickElement251() {
        element251.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[4]/span/a")
    public WebElement element252;

    public void clickElement252() {
        element252.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[5]/span/a")
    public WebElement element253;

    public void clickElement253() {
        element253.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[6]/span/a")
    public WebElement element254;

    public void clickElement254() {
        element254.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[7]/span/a")
    public WebElement element255;

    public void clickElement255() {
        element255.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[8]/span/a")
    public WebElement element256;

    public void clickElement256() {
        element256.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[9]/span/a")
    public WebElement element257;

    public void clickElement257() {
        element257.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[10]/span/a")
    public WebElement element258;

    public void clickElement258() {
        element258.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[11]/span/a")
    public WebElement element259;

    public void clickElement259() {
        element259.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[12]/span/a")
    public WebElement element260;

    public void clickElement260() {
        element260.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[13]/span/a")
    public WebElement element261;

    public void clickElement261() {
        element261.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[14]/span/a")
    public WebElement element262;

    public void clickElement262() {
        element262.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[15]/span/a")
    public WebElement element263;

    public void clickElement263() {
        element263.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[16]/span/a")
    public WebElement element264;

    public void clickElement264() {
        element264.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[17]/span/a")
    public WebElement element265;

    public void clickElement265() {
        element265.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[18]/span/a")
    public WebElement element266;

    public void clickElement266() {
        element266.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[19]/span/a")
    public WebElement element267;

    public void clickElement267() {
        element267.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[20]/span/a")
    public WebElement element268;

    public void clickElement268() {
        element268.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[21]/span/a")
    public WebElement element269;

    public void clickElement269() {
        element269.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[22]/span/a")
    public WebElement element270;

    public void clickElement270() {
        element270.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[23]/span/a")
    public WebElement element271;

    public void clickElement271() {
        element271.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[24]/span/a")
    public WebElement element272;

    public void clickElement272() {
        element272.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[25]/span/a")
    public WebElement element273;

    public void clickElement273() {
        element273.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[26]/span/a")
    public WebElement element274;

    public void clickElement274() {
        element274.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[27]/span/a")
    public WebElement element275;

    public void clickElement275() {
        element275.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[28]/span/a")
    public WebElement element276;

    public void clickElement276() {
        element276.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[29]/span/a")
    public WebElement element277;

    public void clickElement277() {
        element277.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/div/ul/li[30]/span/a")
    public WebElement element278;

    public void clickElement278() {
        element278.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/a")
    public WebElement element279;

    public void clickElement279() {
        element279.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[8]/div/div/div[2]/a[2]")
    public WebElement element280;

    public void clickElement280() {
        element280.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[9]/div/div[2]/div/div/a")
    public WebElement element281;

    public void clickElement281() {
        element281.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[9]/div/div[2]/div/div[2]/a")
    public WebElement element282;

    public void clickElement282() {
        element282.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[9]/div/div[2]/div/div[3]/a")
    public WebElement element283;

    public void clickElement283() {
        element283.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[9]/div/div[2]/div/div[4]/a")
    public WebElement element284;

    public void clickElement284() {
        element284.click();
    }

    @FindBy(id="a-autoid-12-announce")
    public WebElement element285;

    public void clickElement285() {
        element285.click();
    }

    @FindBy(id="a-autoid-13-announce")
    public WebElement element286;

    public void clickElement286() {
        element286.click();
    }

    @FindBy(id="a-autoid-14-announce")
    public WebElement element287;

    public void clickElement287() {
        element287.click();
    }

    @FindBy(id="a-autoid-15-announce")
    public WebElement element288;

    public void clickElement288() {
        element288.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[10]/div/div[2]/div/div/a")
    public WebElement element289;

    public void clickElement289() {
        element289.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[10]/div/div[2]/div/div[2]/a")
    public WebElement element290;

    public void clickElement290() {
        element290.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[10]/div/div[2]/div/div[3]/a")
    public WebElement element291;

    public void clickElement291() {
        element291.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[10]/div/div[2]/div/div[4]/a")
    public WebElement element292;

    public void clickElement292() {
        element292.click();
    }

    @FindBy(id="a-autoid-16-announce")
    public WebElement element293;

    public void clickElement293() {
        element293.click();
    }

    @FindBy(id="a-autoid-17-announce")
    public WebElement element294;

    public void clickElement294() {
        element294.click();
    }

    @FindBy(id="a-autoid-18-announce")
    public WebElement element295;

    public void clickElement295() {
        element295.click();
    }

    @FindBy(id="a-autoid-19-announce")
    public WebElement element296;

    public void clickElement296() {
        element296.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[11]/div/div[2]/div/div/a")
    public WebElement element297;

    public void clickElement297() {
        element297.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[11]/div/div[2]/div/div[2]/a")
    public WebElement element298;

    public void clickElement298() {
        element298.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[11]/div/div[2]/div/div[3]/a")
    public WebElement element299;

    public void clickElement299() {
        element299.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[11]/div/div[2]/div/div[4]/a")
    public WebElement element300;

    public void clickElement300() {
        element300.click();
    }

    @FindBy(id="a-autoid-20-announce")
    public WebElement element301;

    public void clickElement301() {
        element301.click();
    }

    @FindBy(id="a-autoid-21-announce")
    public WebElement element302;

    public void clickElement302() {
        element302.click();
    }

    @FindBy(id="a-autoid-22-announce")
    public WebElement element303;

    public void clickElement303() {
        element303.click();
    }

    @FindBy(id="a-autoid-23-announce")
    public WebElement element304;

    public void clickElement304() {
        element304.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[12]/div/div[2]/div/div/a")
    public WebElement element305;

    public void clickElement305() {
        element305.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[12]/div/div[2]/div/div[2]/a")
    public WebElement element306;

    public void clickElement306() {
        element306.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[12]/div/div[2]/div/div[3]/a")
    public WebElement element307;

    public void clickElement307() {
        element307.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[12]/div/div[2]/div/div[4]/a")
    public WebElement element308;

    public void clickElement308() {
        element308.click();
    }

    @FindBy(id="a-autoid-24-announce")
    public WebElement element309;

    public void clickElement309() {
        element309.click();
    }

    @FindBy(id="a-autoid-25-announce")
    public WebElement element310;

    public void clickElement310() {
        element310.click();
    }

    @FindBy(id="a-autoid-26-announce")
    public WebElement element311;

    public void clickElement311() {
        element311.click();
    }

    @FindBy(id="a-autoid-27-announce")
    public WebElement element312;

    public void clickElement312() {
        element312.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div/span/a")
    public WebElement element313;

    public void clickElement313() {
        element313.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/div/ul/li/span/a")
    public WebElement element314;

    public void clickElement314() {
        element314.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/div/ul/li[2]/span/a")
    public WebElement element315;

    public void clickElement315() {
        element315.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/div/ul/li[3]/span/a")
    public WebElement element316;

    public void clickElement316() {
        element316.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/div/ul/li[4]/span/a")
    public WebElement element317;

    public void clickElement317() {
        element317.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/div/ul/li[5]/span/a")
    public WebElement element318;

    public void clickElement318() {
        element318.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/div/ul/li[6]/span/a")
    public WebElement element319;

    public void clickElement319() {
        element319.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/div/ul/li[7]/span/a")
    public WebElement element320;

    public void clickElement320() {
        element320.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/div/ul/li[8]/span/a")
    public WebElement element321;

    public void clickElement321() {
        element321.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/div/ul/li[9]/span/a")
    public WebElement element322;

    public void clickElement322() {
        element322.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/div/ul/li[10]/span/a")
    public WebElement element323;

    public void clickElement323() {
        element323.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/div/ul/li[11]/span/a")
    public WebElement element324;

    public void clickElement324() {
        element324.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/div/ul/li[12]/span/a")
    public WebElement element325;

    public void clickElement325() {
        element325.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/div/ul/li[13]/span/a")
    public WebElement element326;

    public void clickElement326() {
        element326.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/div/ul/li[14]/span/a")
    public WebElement element327;

    public void clickElement327() {
        element327.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/div/ul/li[15]/span/a")
    public WebElement element328;

    public void clickElement328() {
        element328.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/div/ul/li[16]/span/a")
    public WebElement element329;

    public void clickElement329() {
        element329.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/div/ul/li[17]/span/a")
    public WebElement element330;

    public void clickElement330() {
        element330.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/div/ul/li[18]/span/a")
    public WebElement element331;

    public void clickElement331() {
        element331.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/a")
    public WebElement element332;

    public void clickElement332() {
        element332.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[13]/div/div/div[2]/a[2]")
    public WebElement element333;

    public void clickElement333() {
        element333.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div/div/a")
    public WebElement element334;

    public void clickElement334() {
        element334.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div/div[4]/button")
    public WebElement element335;

    public void clickElement335() {
        element335.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div/div[4]/div/button")
    public WebElement element336;

    public void clickElement336() {
        element336.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div/div[4]/button[2]")
    public WebElement element337;

    public void clickElement337() {
        element337.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div/div[4]/div[9]/button")
    public WebElement element338;

    public void clickElement338() {
        element338.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div/div[4]/div[10]/button")
    public WebElement element339;

    public void clickElement339() {
        element339.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div/div[4]/div[11]/button")
    public WebElement element340;

    public void clickElement340() {
        element340.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div/div[5]/div/div/fieldset/select")
    public WebElement element341;

    public void selectFromElement341(String value) {
        new Select(element341).selectByVisibleText(value);
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div/div[5]/div/div/fieldset/span/select")
    public WebElement element342;

    public void selectFromElement342(String value) {
        new Select(element342).selectByVisibleText(value);
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div/div[5]/div/div/fieldset[2]/select")
    public WebElement element343;

    public void selectFromElement343(String value) {
        new Select(element343).selectByVisibleText(value);
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div/div[5]/div/div/fieldset[2]/span/select")
    public WebElement element344;

    public void selectFromElement344(String value) {
        new Select(element344).selectByVisibleText(value);
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div/div[5]/div/div/fieldset[3]/select")
    public WebElement element345;

    public void selectFromElement345(String value) {
        new Select(element345).selectByVisibleText(value);
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div/div[5]/div/div/fieldset[3]/span/select")
    public WebElement element346;

    public void selectFromElement346(String value) {
        new Select(element346).selectByVisibleText(value);
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div/div[5]/div/div[2]/fieldset/select")
    public WebElement element347;

    public void selectFromElement347(String value) {
        new Select(element347).selectByVisibleText(value);
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div/div[5]/div/div[2]/fieldset[2]/select")
    public WebElement element348;

    public void selectFromElement348(String value) {
        new Select(element348).selectByVisibleText(value);
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div/div[5]/div/div[2]/fieldset[3]/select")
    public WebElement element349;

    public void selectFromElement349(String value) {
        new Select(element349).selectByVisibleText(value);
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div/div[5]/div/div[3]/button")
    public WebElement element350;

    public void clickElement350() {
        element350.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div/div[5]/div/div[3]/button[2]")
    public WebElement element351;

    public void clickElement351() {
        element351.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div/div[5]/button")
    public WebElement element352;

    public void clickElement352() {
        element352.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div[2]/button")
    public WebElement element353;

    public void clickElement353() {
        element353.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div[2]/div[5]/div/button")
    public WebElement element354;

    public void clickElement354() {
        element354.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div/div[2]/div[5]/button")
    public WebElement element355;

    public void clickElement355() {
        element355.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div[2]/span[2]/a")
    public WebElement element356;

    public void clickElement356() {
        element356.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div/div[2]/span[2]/span/div/a")
    public WebElement element357;

    public void clickElement357() {
        element357.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div[2]/div/a")
    public WebElement element358;

    public void clickElement358() {
        element358.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[14]/div/div/div[2]/div[2]/div/a[2]")
    public WebElement element359;

    public void clickElement359() {
        element359.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[15]/div/div[2]/div/div/a")
    public WebElement element360;

    public void clickElement360() {
        element360.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[15]/div/div[2]/div/div[2]/a")
    public WebElement element361;

    public void clickElement361() {
        element361.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[15]/div/div[2]/div/div[3]/a")
    public WebElement element362;

    public void clickElement362() {
        element362.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[15]/div/div[2]/div/div[4]/a")
    public WebElement element363;

    public void clickElement363() {
        element363.click();
    }

    @FindBy(id="a-autoid-28-announce")
    public WebElement element364;

    public void clickElement364() {
        element364.click();
    }

    @FindBy(id="a-autoid-29-announce")
    public WebElement element365;

    public void clickElement365() {
        element365.click();
    }

    @FindBy(id="a-autoid-30-announce")
    public WebElement element366;

    public void clickElement366() {
        element366.click();
    }

    @FindBy(id="a-autoid-31-announce")
    public WebElement element367;

    public void clickElement367() {
        element367.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[16]/div/div[2]/div/div/a")
    public WebElement element368;

    public void clickElement368() {
        element368.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[16]/div/div[2]/div/div[2]/a")
    public WebElement element369;

    public void clickElement369() {
        element369.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[16]/div/div[2]/div/div[3]/a")
    public WebElement element370;

    public void clickElement370() {
        element370.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[16]/div/div[2]/div/div[4]/a")
    public WebElement element371;

    public void clickElement371() {
        element371.click();
    }

    @FindBy(id="a-autoid-32-announce")
    public WebElement element372;

    public void clickElement372() {
        element372.click();
    }

    @FindBy(id="a-autoid-33-announce")
    public WebElement element373;

    public void clickElement373() {
        element373.click();
    }

    @FindBy(id="a-autoid-34-announce")
    public WebElement element374;

    public void clickElement374() {
        element374.click();
    }

    @FindBy(id="a-autoid-35-announce")
    public WebElement element375;

    public void clickElement375() {
        element375.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[17]/div/div[2]/div/div/a")
    public WebElement element376;

    public void clickElement376() {
        element376.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[17]/div/div[2]/div/div[2]/a")
    public WebElement element377;

    public void clickElement377() {
        element377.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[17]/div/div[2]/div[2]/div/a")
    public WebElement element378;

    public void clickElement378() {
        element378.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[17]/div/div[2]/div[2]/div[2]/a")
    public WebElement element379;

    public void clickElement379() {
        element379.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[17]/div/div[3]/a")
    public WebElement element380;

    public void clickElement380() {
        element380.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[18]/div/div[2]/div/div/a")
    public WebElement element381;

    public void clickElement381() {
        element381.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[18]/div/div[2]/div/div[2]/a")
    public WebElement element382;

    public void clickElement382() {
        element382.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[18]/div/div[2]/div/div[3]/a")
    public WebElement element383;

    public void clickElement383() {
        element383.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[18]/div/div[2]/div/div[4]/a")
    public WebElement element384;

    public void clickElement384() {
        element384.click();
    }

    @FindBy(id="a-autoid-36-announce")
    public WebElement element385;

    public void clickElement385() {
        element385.click();
    }

    @FindBy(id="a-autoid-37-announce")
    public WebElement element386;

    public void clickElement386() {
        element386.click();
    }

    @FindBy(id="a-autoid-38-announce")
    public WebElement element387;

    public void clickElement387() {
        element387.click();
    }

    @FindBy(id="a-autoid-39-announce")
    public WebElement element388;

    public void clickElement388() {
        element388.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div/span/a")
    public WebElement element389;

    public void clickElement389() {
        element389.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li/span/a")
    public WebElement element390;

    public void clickElement390() {
        element390.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li[2]/span/a")
    public WebElement element391;

    public void clickElement391() {
        element391.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li[3]/span/a")
    public WebElement element392;

    public void clickElement392() {
        element392.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li[4]/span/a")
    public WebElement element393;

    public void clickElement393() {
        element393.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li[5]/span/a")
    public WebElement element394;

    public void clickElement394() {
        element394.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li[6]/span/a")
    public WebElement element395;

    public void clickElement395() {
        element395.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li[7]/span/a")
    public WebElement element396;

    public void clickElement396() {
        element396.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li[8]/span/a")
    public WebElement element397;

    public void clickElement397() {
        element397.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li[9]/span/a")
    public WebElement element398;

    public void clickElement398() {
        element398.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li[10]/span/a")
    public WebElement element399;

    public void clickElement399() {
        element399.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li[11]/span/a")
    public WebElement element400;

    public void clickElement400() {
        element400.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li[12]/span/a")
    public WebElement element401;

    public void clickElement401() {
        element401.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li[13]/span/a")
    public WebElement element402;

    public void clickElement402() {
        element402.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li[14]/span/a")
    public WebElement element403;

    public void clickElement403() {
        element403.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li[15]/span/a")
    public WebElement element404;

    public void clickElement404() {
        element404.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li[16]/span/a")
    public WebElement element405;

    public void clickElement405() {
        element405.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li[17]/span/a")
    public WebElement element406;

    public void clickElement406() {
        element406.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li[18]/span/a")
    public WebElement element407;

    public void clickElement407() {
        element407.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li[19]/span/a")
    public WebElement element408;

    public void clickElement408() {
        element408.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/div/ul/li[20]/span/a")
    public WebElement element409;

    public void clickElement409() {
        element409.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/a")
    public WebElement element410;

    public void clickElement410() {
        element410.click();
    }

    @FindBy(xpath="/html/body/div/div/div[2]/div[2]/div/div[19]/div/div/div[2]/a[2]")
    public WebElement element411;

    public void clickElement411() {
        element411.click();
    }

    @FindBy(xpath="/html/body/div/div[2]/div/div[2]/div/div[2]/div/div/div[2]/a")
    public WebElement element412;

    public void clickElement412() {
        element412.click();
    }

    @FindBy(id="navBackToTop")
    public WebElement element413;

    public void clickElement413() {
        element413.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div/ul/li/a")
    public WebElement element414;

    public void clickElement414() {
        element414.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div/ul/li[2]/a")
    public WebElement element415;

    public void clickElement415() {
        element415.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div/ul/li[3]/a")
    public WebElement element416;

    public void clickElement416() {
        element416.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div/ul/li[4]/a")
    public WebElement element417;

    public void clickElement417() {
        element417.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div[3]/ul/li/a")
    public WebElement element418;

    public void clickElement418() {
        element418.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div[3]/ul/li[2]/a")
    public WebElement element419;

    public void clickElement419() {
        element419.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div[3]/ul/li[3]/a")
    public WebElement element420;

    public void clickElement420() {
        element420.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div[5]/ul/li/a")
    public WebElement element421;

    public void clickElement421() {
        element421.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div[5]/ul/li[2]/a")
    public WebElement element422;

    public void clickElement422() {
        element422.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div[5]/ul/li[3]/a")
    public WebElement element423;

    public void clickElement423() {
        element423.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div[5]/ul/li[4]/a")
    public WebElement element424;

    public void clickElement424() {
        element424.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div[5]/ul/li[5]/a")
    public WebElement element425;

    public void clickElement425() {
        element425.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div[5]/ul/li[6]/a")
    public WebElement element426;

    public void clickElement426() {
        element426.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div[5]/ul/li[7]/a")
    public WebElement element427;

    public void clickElement427() {
        element427.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div[5]/ul/li[8]/a")
    public WebElement element428;

    public void clickElement428() {
        element428.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div[5]/ul/li[9]/a")
    public WebElement element429;

    public void clickElement429() {
        element429.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div[7]/ul/li/a")
    public WebElement element430;

    public void clickElement430() {
        element430.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div[7]/ul/li[2]/a")
    public WebElement element431;

    public void clickElement431() {
        element431.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div[7]/ul/li[3]/a")
    public WebElement element432;

    public void clickElement432() {
        element432.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div[7]/ul/li[4]/a")
    public WebElement element433;

    public void clickElement433() {
        element433.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div[7]/ul/li[5]/a")
    public WebElement element434;

    public void clickElement434() {
        element434.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div/div/div[7]/ul/li[6]/a")
    public WebElement element435;

    public void clickElement435() {
        element435.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div[3]/span/div/a")
    public WebElement element436;

    public void clickElement436() {
        element436.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div[3]/span[2]/div/div/a")
    public WebElement element437;

    public void clickElement437() {
        element437.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div[3]/span[2]/div/div/button")
    public WebElement element438;

    public void clickElement438() {
        element438.click();
    }

    @FindBy(id="icp-touch-link-country")
    public WebElement element439;

    public void clickElement439() {
        element439.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div[4]/div/ul/li/a")
    public WebElement element440;

    public void clickElement440() {
        element440.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div[4]/div/ul/li[3]/a")
    public WebElement element441;

    public void clickElement441() {
        element441.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div[4]/div/ul/li[5]/a")
    public WebElement element442;

    public void clickElement442() {
        element442.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div[4]/div/ul/li[7]/a")
    public WebElement element443;

    public void clickElement443() {
        element443.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div[4]/div/ul[2]/li/a")
    public WebElement element444;

    public void clickElement444() {
        element444.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div[4]/div/ul[2]/li[3]/a")
    public WebElement element445;

    public void clickElement445() {
        element445.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div[4]/div/ul[2]/li[5]/a")
    public WebElement element446;

    public void clickElement446() {
        element446.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div[4]/div/ul[2]/li[7]/a")
    public WebElement element447;

    public void clickElement447() {
        element447.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div[5]/ul/li/a")
    public WebElement element448;

    public void clickElement448() {
        element448.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div[5]/ul/li[2]/a")
    public WebElement element449;

    public void clickElement449() {
        element449.click();
    }

    @FindBy(xpath="/html/body/div/div[3]/div[5]/ul/li[3]/a")
    public WebElement element450;

    public void clickElement450() {
        element450.click();
    }

    @FindBy(name="ue_back")
    public WebElement element451;

    public void typeIntoElement451(String text) {
        element451.sendKeys(text);
    }

}
