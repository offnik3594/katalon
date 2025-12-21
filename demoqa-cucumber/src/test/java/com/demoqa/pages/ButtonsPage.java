
package com.demoqa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ButtonsPage extends BasePage {
    public ButtonsPage(WebDriver driver) { super(driver); }
    @FindBy(id = "doubleClickBtn") public WebElement doubleClickBtn;
    @FindBy(id = "rightClickBtn") public WebElement rightClickBtn;
    @FindBy(xpath = "//*[text()='Click Me']") public WebElement clickMeBtn;
    public void open() { driver.get("https://demoqa.com/buttons"); }
}
