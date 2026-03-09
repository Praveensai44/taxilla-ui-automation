package com.taxilla.stepDefinitions;

import com.taxilla.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;

import java.sql.Driver;

public class LoginStepDefs {

    LoginPage loginPage;

    @Given(": user launches the application")
    public void userLaunchesTheApplication() {
        loginPage = new LoginPage();
    }

    @Then("user enters valid {string} and {string}")
    public void userEntersValidAnd(String userName, String password) {
        loginPage.enterUserName(userName);
        loginPage.enterPassword(password);

    }

    @Then("user click on submit button.")
    public void userClickOnSubmitButton() {
        loginPage.clickSubmit();
        
    }

    @Then("user enters {string} and {string}")
    public void userEntersAnd(String arg0, String arg1) {
        loginPage.enterSecQuestions(arg0,arg1);
    }

    @Then("user click on login button")
    public void userClickOnLoginButton() {
        loginPage.clickOnSubmitButton();

    }


    @Then("user navigated to application home page and seen {string}")
    public void userNavigatedToApplicationHomePageAndSeen(String arg0) {
        loginPage.verifyHomePage(arg0);
    }
}
