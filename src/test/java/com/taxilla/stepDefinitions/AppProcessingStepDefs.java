package com.taxilla.stepDefinitions;

import com.taxilla.pages.AppProcessing;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AppProcessingStepDefs {

    AppProcessing appProcessing = new AppProcessing();

    @When("user search for that {string}")
    public void userSearchForThat(String arg0) {
        appProcessing.appSearch(arg0);
    }

    @Then("user clicks in process now button")
    public void userClicksInProcessNowButton() {
        appProcessing.clickOnAppSettingsandProcessNow();
    }
    @Then("user fills precapture fields")
    public void userFillsPrecaptureFields() {
        appProcessing.fillPrecaptureFileds();

    }
    @Then("user clicks on Add Data Button")
    public void userClicksOnAddDataButton() {
        appProcessing.clickOnAddData();
    }
    @Then("user click on Select Transformation dropdown")
    public void userClickOnSelectTransformationDropdown() {
        appProcessing.clickSelectTransformationDropDown();
    }
    @Then("user search for the {string}")
    public void userSearchForThe(String arg0) {
        appProcessing.enterTransformationName(arg0);
    }


    @Then("user selects electron form")
    public void userSelectsElectronForm() {
    }

    @Then("user clicks on initiate process now button")
    public void userClicksOnInitiateProcessNowButton() {
    }

    @Then("user seen the message request initiated successfully")
    public void userSeenTheMessageRequestInitiatedSuccessfully() {
    }



}
