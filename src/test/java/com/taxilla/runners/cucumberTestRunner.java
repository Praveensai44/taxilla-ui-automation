package com.taxilla.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/com/taxilla/features",
        glue = {"com.taxilla.stepDefinitions","com.taxilla.hooks"},
        plugin = {"pretty",
                "html:target/cucumber-reports.html",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"

        },
        monochrome = true

)

public class cucumberTestRunner extends AbstractTestNGCucumberTests {


}
