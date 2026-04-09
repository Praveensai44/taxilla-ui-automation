package com.taxilla.hooks;

import com.taxilla.pages.LoginPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.bs.A;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.config.ConfigReader;
import utils.driver.DriverFactory;


public class Hooks {

    @Before(order = 0)
    public void setUp() {
        System.out.println("Hooks executed");
        DriverFactory.initDriver();
        DriverFactory.getDriver().get(ConfigReader.getProperty("baseUrl"));
    }

    @After
    public void teardown(Scenario scenario) {
        if (scenario.isFailed()) {

            byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver())
                    .getScreenshotAs(OutputType.BYTES);

            scenario.attach(screenshot, "image/png", scenario.getName());
        }
        DriverFactory.quitDriver();
    }

    @Before(value = "@login", order = 1)
    public void login(){
        String UserName = ConfigReader.getProperty("username");
        String Password = ConfigReader.getProperty("password");
        System.out.println("UserName" + UserName);
        String SecQ1 = ConfigReader.getProperty("secq1");
        String SecQ2 = ConfigReader.getProperty("secq2");

        LoginPage loginPage = new LoginPage();

        loginPage.enterUserName(UserName);
        loginPage.enterPassword(Password);
        loginPage.clickSubmit();
        loginPage.enterSecQuestions(SecQ1,SecQ2);
        loginPage.clickOnSubmitButton();

    }






}
