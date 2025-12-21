
package com.demoqa.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
public class AlertsPage extends BasePage {
    public AlertsPage(WebDriver driver){ super(driver); }
    @FindBy(id="alertButton") public WebElement alertBtn;
    public void open(){ driver.get("https://demoqa.com/alerts"); }
}
