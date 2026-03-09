package com.taxilla.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.bs.A;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.config.ConfigReader;
import utils.driver.DriverFactory;


public class Hooks {

    @Before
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







}
