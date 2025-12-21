
package com.demoqa.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
public class DatePickerPage extends BasePage {
    public DatePickerPage(WebDriver driver){ super(driver); }
    @FindBy(id="datePickerMonthYearInput") public WebElement dateInput;
    public void open(){ driver.get("https://demoqa.com/date-picker"); }
}
