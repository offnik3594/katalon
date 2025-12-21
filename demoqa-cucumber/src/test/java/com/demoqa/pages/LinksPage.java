
package com.demoqa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LinksPage extends BasePage {
    public LinksPage(WebDriver driver){ super(driver); }
    @FindBy(id="simpleLink") public WebElement homeLink;
    public void open(){ driver.get("https://demoqa.com/links"); }
}
