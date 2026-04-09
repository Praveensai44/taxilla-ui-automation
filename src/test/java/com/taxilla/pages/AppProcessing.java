package com.taxilla.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.driver.DriverFactory;
import utils.waits.WaitUtils;

public class AppProcessing {

    WebDriver driver;
    WaitUtils waitUtils;

    public AppProcessing(){
        this.driver = DriverFactory.getDriver();
        this.waitUtils = new WaitUtils(driver);
    }

    By txt_appsearchBox = By.xpath("//div[@class='assetSearch']//input");
    By btn_appsettings = By.xpath("(//span[text()='Empolyee_details']/ancestor::div//span[text()='more_vert'])[1]");
    By btn_processnow = By.xpath("//span[text()='Process Now']");
    By txt_precapfiled1 = By.xpath("(//input[@title='Name Of employee'])[1]");
    By txt_precapfiled2 = By.xpath("(//input[@title='Age of employee'])[1]");
    By btn_addData = By.xpath("//span[text()='Next: Add Data']");
    By dropDown_selectTransformation = By.xpath("//mat-label[text()='Select Transformation']");
    By txt_transformationSearch = By.xpath("//span[text()='Please select']/ancestor::div[contains(@class,'cdk-overlay-pane')]//input");
    public void appSearch(String appName){
        waitUtils.waitForVisibility(txt_appsearchBox).sendKeys(appName);
    }

    public void clickOnAppSettingsandProcessNow(){
        waitUtils.waitForClickability(btn_appsettings).click();
        waitUtils.waitForClickability(btn_processnow).click();
    }

    public void fillPrecaptureFileds(){
        String value = "AutomationProcess" + System.currentTimeMillis();
        int number = (int) (Math.random() * 1000);

        waitUtils.waitForVisibility(txt_precapfiled1).sendKeys(value);
        waitUtils.waitForVisibility(txt_precapfiled2).sendKeys(String.valueOf(number));
    }

    public void clickOnAddData(){
        waitUtils.waitForVisibility(btn_addData);
        waitUtils.waitForClickability(btn_addData);
//        waitUtils.waitAndClick(btn_addData);
        System.out.println("Pre capture fields data filled successfully");
    }

    public void clickSelectTransformationDropDown(){
        waitUtils.waitForVisibility(dropDown_selectTransformation);
        waitUtils.waitForClickability(dropDown_selectTransformation).click();
    }

    public void enterTransformationName(String transformationName){
        waitUtils.waitForVisibility(txt_transformationSearch).sendKeys(transformationName);
    }


}
