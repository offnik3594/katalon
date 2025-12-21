
package com.demoqa.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
public class PracticeFormPage extends BasePage {
    public PracticeFormPage(WebDriver driver){ super(driver); }
    @FindBy(id="firstName") public WebElement firstName;
    @FindBy(id="lastName") public WebElement lastName;
    @FindBy(id="userEmail") public WebElement email;
    @FindBy(id="submit") public WebElement submitBtn;
    public void open(){ driver.get("https://demoqa.com/automation-practice-form"); }
}
