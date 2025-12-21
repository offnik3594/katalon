
package com.demoqa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TextBoxPage extends BasePage {
    public TextBoxPage(WebDriver driver) { super(driver); }
    @FindBy(id = "userName") public WebElement fullName;
    @FindBy(id = "userEmail") public WebElement email;
    @FindBy(id = "currentAddress") public WebElement currentAddress;
    @FindBy(id = "permanentAddress") public WebElement permanentAddress;
    @FindBy(id = "submit") public WebElement submitBtn;
    @FindBy(id = "output") public WebElement output;

    public void open() { driver.get("https://demoqa.com/text-box"); }
}
