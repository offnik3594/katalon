
package com.demoqa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class WebTablesPage extends BasePage {
    public WebTablesPage(WebDriver driver) { super(driver); }
    @FindBy(id="addNewRecordButton") public WebElement addBtn;
    @FindBy(id="searchBox") public WebElement searchBox;
    public void open(){ driver.get("https://demoqa.com/webtables"); }
}
