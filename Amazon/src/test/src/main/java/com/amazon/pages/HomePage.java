package com.amazon.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class HomePage {

    private WebDriver driver;

    public GeneratedPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(By.cssSelector("#root:nth-of-type(1)"))
    private WebElement _root_1;

    public void click__root_1() {
        _root_1.click();
    }

    public void type__root_1(String text) {
        _root_1.sendKeys(text);
    }

    public String getText__root_1() {
        return _root_1.getText();
    }

    @FindBy(By.cssSelector("meta:nth-of-type(2)"))
    private WebElement meta_2;

    public void click_meta_2() {
        meta_2.click();
    }

    public void type_meta_2(String text) {
        meta_2.sendKeys(text);
    }

    public String getText_meta_2() {
        return meta_2.getText();
    }

    @FindBy(By.cssSelector("meta:nth-of-type(3)"))
    private WebElement meta_3;

    public void click_meta_3() {
        meta_3.click();
    }

    public void type_meta_3(String text) {
        meta_3.sendKeys(text);
    }

    public String getText_meta_3() {
        return meta_3.getText();
    }

    @FindBy(By.cssSelector("meta:nth-of-type(4)"))
    private WebElement meta_4;

    public void click_meta_4() {
        meta_4.click();
    }

    public void type_meta_4(String text) {
        meta_4.sendKeys(text);
    }

    public String getText_meta_4() {
        return meta_4.getText();
    }

    @FindBy(By.xpath("//*[text()='Amazon.in']"))
    private WebElement title_amazonin;

    public void click_title_amazonin() {
        title_amazonin.click();
    }

    public void type_title_amazonin(String text) {
        title_amazonin.sendKeys(text);
    }

    public String getText_title_amazonin() {
        return title_amazonin.getText();
    }

    @FindBy(By.name("viewport"))
    private WebElement viewport;

    public void click_viewport() {
        viewport.click();
    }

    public void type_viewport(String text) {
        viewport.sendKeys(text);
    }

    public String getText_viewport() {
        return viewport.getText();
    }

    @FindBy(By.cssSelector("link:nth-of-type(7)"))
    private WebElement link_7;

    public void click_link_7() {
        link_7.click();
    }

    public void type_link_7(String text) {
        link_7.sendKeys(text);
    }

    public String getText_link_7() {
        return link_7.getText();
    }

    @FindBy(By.cssSelector("body:nth-of-type(8)"))
    private WebElement body_8;

    public void click_body_8() {
        body_8.click();
    }

    public void type_body_8(String text) {
        body_8.sendKeys(text);
    }

    public String getText_body_8() {
        return body_8.getText();
    }

    @FindBy(By.cssSelector("div:nth-of-type(9)"))
    private WebElement div_9;

    public void click_div_9() {
        div_9.click();
    }

    public void type_div_9(String text) {
        div_9.sendKeys(text);
    }

    public String getText_div_9() {
        return div_9.getText();
    }

    @FindBy(By.cssSelector("div:nth-of-type(10)"))
    private WebElement div_10;

    public void click_div_10() {
        div_10.click();
    }

    public void type_div_10(String text) {
        div_10.sendKeys(text);
    }

    public String getText_div_10() {
        return div_10.getText();
    }

    @FindBy(By.cssSelector("div:nth-of-type(11)"))
    private WebElement div_11;

    public void click_div_11() {
        div_11.click();
    }

    public void type_div_11(String text) {
        div_11.sendKeys(text);
    }

    public String getText_div_11() {
        return div_11.getText();
    }

    @FindBy(By.cssSelector("i:nth-of-type(12)"))
    private WebElement i_12;

    public void click_i_12() {
        i_12.click();
    }

    public void type_i_12(String text) {
        i_12.sendKeys(text);
    }

    public String getText_i_12() {
        return i_12.getText();
    }

    @FindBy(By.cssSelector("div:nth-of-type(13)"))
    private WebElement div_13;

    public void click_div_13() {
        div_13.click();
    }

    public void type_div_13(String text) {
        div_13.sendKeys(text);
    }

    public String getText_div_13() {
        return div_13.getText();
    }

    @FindBy(By.cssSelector("div:nth-of-type(14)"))
    private WebElement div_14;

    public void click_div_14() {
        div_14.click();
    }

    public void type_div_14(String text) {
        div_14.sendKeys(text);
    }

    public String getText_div_14() {
        return div_14.getText();
    }

    @FindBy(By.cssSelector("i:nth-of-type(15)"))
    private WebElement i_15;

    public void click_i_15() {
        i_15.click();
    }

    public void type_i_15(String text) {
        i_15.sendKeys(text);
    }

    public String getText_i_15() {
        return i_15.getText();
    }

    @FindBy(By.cssSelector("h4:nth-of-type(16)"))
    private WebElement h4_16;

    public void click_h4_16() {
        h4_16.click();
    }

    public void type_h4_16(String text) {
        h4_16.sendKeys(text);
    }

    public String getText_h4_16() {
        return h4_16.getText();
    }

    @FindBy(By.xpath("//*[text()='Continue shopping']"))
    private WebElement div_continue_shopping;

    public void click_div_continue_shopping() {
        div_continue_shopping.click();
    }

    public void type_div_continue_shopping(String text) {
        div_continue_shopping.sendKeys(text);
    }

    public String getText_div_continue_shopping() {
        return div_continue_shopping.getText();
    }

    @FindBy(By.xpath("//*[text()='Continue shopping']"))
    private WebElement form_continue_shopping;

    public void click_form_continue_shopping() {
        form_continue_shopping.click();
    }

    public void type_form_continue_shopping(String text) {
        form_continue_shopping.sendKeys(text);
    }

    public String getText_form_continue_shopping() {
        return form_continue_shopping.getText();
    }

    @FindBy(By.name("amzn"))
    private WebElement amzn;

    public void click_amzn() {
        amzn.click();
    }

    public void type_amzn(String text) {
        amzn.sendKeys(text);
    }

    public String getText_amzn() {
        return amzn.getText();
    }

    @FindBy(By.name("amzn-r"))
    private WebElement amzn_r;

    public void click_amzn_r() {
        amzn_r.click();
    }

    public void type_amzn_r(String text) {
        amzn_r.sendKeys(text);
    }

    public String getText_amzn_r() {
        return amzn_r.getText();
    }

    @FindBy(By.name("field-keywords"))
    private WebElement field_keywords;

    public void click_field_keywords() {
        field_keywords.click();
    }

    public void type_field_keywords(String text) {
        field_keywords.sendKeys(text);
    }

    public String getText_field_keywords() {
        return field_keywords.getText();
    }

    @FindBy(By.xpath("//*[text()='Continue shopping']"))
    private WebElement span_continue_shopping;

    public void click_span_continue_shopping() {
        span_continue_shopping.click();
    }

    public void type_span_continue_shopping(String text) {
        span_continue_shopping.sendKeys(text);
    }

    public String getText_span_continue_shopping() {
        return span_continue_shopping.getText();
    }

    @FindBy(By.xpath("//*[text()='Continue shopping']"))
    private WebElement button_continue_shopping;

    public void click_button_continue_shopping() {
        button_continue_shopping.click();
    }

    public void type_button_continue_shopping(String text) {
        button_continue_shopping.sendKeys(text);
    }

    public String getText_button_continue_shopping() {
        return button_continue_shopping.getText();
    }

    @FindBy(By.cssSelector("div:nth-of-type(29)"))
    private WebElement div_29;

    public void click_div_29() {
        div_29.click();
    }

    public void type_div_29(String text) {
        div_29.sendKeys(text);
    }

    public String getText_div_29() {
        return div_29.getText();
    }

    @FindBy(By.cssSelector("div:nth-of-type(30)"))
    private WebElement div_30;

    public void click_div_30() {
        div_30.click();
    }

    public void type_div_30(String text) {
        div_30.sendKeys(text);
    }

    public String getText_div_30() {
        return div_30.getText();
    }

    @FindBy(By.cssSelector("div:nth-of-type(31)"))
    private WebElement div_31;

    public void click_div_31() {
        div_31.click();
    }

    public void type_div_31(String text) {
        div_31.sendKeys(text);
    }

    public String getText_div_31() {
        return div_31.getText();
    }

    @FindBy(By.xpath("//*[text()='Conditions of Use & Sale']"))
    private WebElement a_conditions_of_use__sale;

    public void click_a_conditions_of_use__sale() {
        a_conditions_of_use__sale.click();
    }

    public void type_a_conditions_of_use__sale(String text) {
        a_conditions_of_use__sale.sendKeys(text);
    }

    public String getText_a_conditions_of_use__sale() {
        return a_conditions_of_use__sale.getText();
    }

    @FindBy(By.cssSelector("span:nth-of-type(33)"))
    private WebElement span_33;

    public void click_span_33() {
        span_33.click();
    }

    public void type_span_33(String text) {
        span_33.sendKeys(text);
    }

    public String getText_span_33() {
        return span_33.getText();
    }

    @FindBy(By.cssSelector("span:nth-of-type(34)"))
    private WebElement span_34;

    public void click_span_34() {
        span_34.click();
    }

    public void type_span_34(String text) {
        span_34.sendKeys(text);
    }

    public String getText_span_34() {
        return span_34.getText();
    }

    @FindBy(By.cssSelector("span:nth-of-type(35)"))
    private WebElement span_35;

    public void click_span_35() {
        span_35.click();
    }

    public void type_span_35(String text) {
        span_35.sendKeys(text);
    }

    public String getText_span_35() {
        return span_35.getText();
    }

    @FindBy(By.cssSelector("span:nth-of-type(36)"))
    private WebElement span_36;

    public void click_span_36() {
        span_36.click();
    }

    public void type_span_36(String text) {
        span_36.sendKeys(text);
    }

    public String getText_span_36() {
        return span_36.getText();
    }

    @FindBy(By.xpath("//*[text()='Privacy Notice']"))
    private WebElement a_privacy_notice;

    public void click_a_privacy_notice() {
        a_privacy_notice.click();
    }

    public void type_a_privacy_notice(String text) {
        a_privacy_notice.sendKeys(text);
    }

    public String getText_a_privacy_notice() {
        return a_privacy_notice.getText();
    }

    @FindBy(By.cssSelector("div:nth-of-type(38)"))
    private WebElement div_38;

    public void click_div_38() {
        div_38.click();
    }

    public void type_div_38(String text) {
        div_38.sendKeys(text);
    }

    public String getText_div_38() {
        return div_38.getText();
    }

    @FindBy(By.cssSelector("noscript:nth-of-type(39)"))
    private WebElement noscript_39;

    public void click_noscript_39() {
        noscript_39.click();
    }

    public void type_noscript_39(String text) {
        noscript_39.sendKeys(text);
    }

    public String getText_noscript_39() {
        return noscript_39.getText();
    }

    @FindBy(By.cssSelector("img:nth-of-type(40)"))
    private WebElement img_40;

    public void click_img_40() {
        img_40.click();
    }

    public void type_img_40(String text) {
        img_40.sendKeys(text);
    }

    public String getText_img_40() {
        return img_40.getText();
    }

}
