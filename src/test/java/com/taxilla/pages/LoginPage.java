package com.taxilla.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.driver.DriverFactory;
import utils.waits.WaitUtils;

import java.time.Instant;

public class LoginPage {
    WebDriver driver;
    WaitUtils waitUtils;


    By txt_username = By.id("userId");
    By txt_password = By.id("userPassword");
    By btn_submit = By.xpath("//button[@title='Submit']");
    By txt_secQ1 = By.xpath("(//div[@class='mat-form-field-infix ng-tns-c2794762957-9']//input)[1]");
    By txt_secQ2 = By.xpath("(//div[@class='mat-form-field-infix ng-tns-c2794762957-10']//input)[1]");
    By btn_secQsubmit = By.xpath("(//button[@title='Submit'])[3]");
    By span_orgName = By.xpath("//span[text()='ETL']");

    public LoginPage(){
        this.driver = DriverFactory.getDriver();
        waitUtils = new WaitUtils(driver);
        System.out.println("Driver inside LoginPage constructor: " + driver);

    }
    public void enterUserName(String userName){
        waitUtils.waitForVisibility(txt_username).sendKeys(userName);
    }
    public void enterPassword(String password){
        waitUtils.waitForVisibility(txt_password).sendKeys(password);
    }
    public void clickSubmit(){
        waitUtils.waitForClickability(btn_submit).click();
    }

    public void enterSecQuestions(String secQ1, String secQ2){
        waitUtils.waitForVisibility(txt_secQ1).sendKeys(secQ1);
        waitUtils.waitForVisibility(txt_secQ2).sendKeys(secQ2);

    }
    public void clickOnSubmitButton(){
        waitUtils.waitForClickability(btn_secQsubmit).click();
    }
    public void verifyHomePage(String orgName) {
        boolean b = waitUtils.waitForVisibility(span_orgName).getText().equals(orgName);
        System.out.println("OrgName: " + b);
    }




}
