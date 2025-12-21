
package com.demoqa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UploadDownloadPage extends BasePage {
    public UploadDownloadPage(WebDriver driver){ super(driver); }
    @FindBy(id="uploadFile") public WebElement uploadInput;
    @FindBy(id="downloadButton") public WebElement downloadBtn;
    public void open(){ driver.get("https://demoqa.com/upload-download"); }
}
