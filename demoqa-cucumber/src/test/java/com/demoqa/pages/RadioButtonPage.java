
package com.demoqa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RadioButtonPage extends BasePage {
    public RadioButtonPage(WebDriver driver) { super(driver); }
    @FindBy(xpath = "//label[@for='yesRadio']") public WebElement yesRadioLbl;
    @FindBy(xpath = "//label[@for='impressiveRadio']") public WebElement impressiveRadioLbl;
    public void open() { driver.get("https://demoqa.com/radio-button"); }
}
