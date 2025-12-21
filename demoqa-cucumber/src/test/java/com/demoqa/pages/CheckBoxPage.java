
package com.demoqa.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
public class CheckBoxPage extends BasePage {
    public CheckBoxPage(WebDriver driver){ super(driver); }
    @FindBy(xpath="//button[@title='Toggle']") public WebElement toggleBtn;
    public void open(){ driver.get("https://demoqa.com/checkbox"); }
}
