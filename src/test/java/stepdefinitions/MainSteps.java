package stepdefinitions;

import hooks.Hooks;
import io.cucumber.java.en.*;
import pages.MainPage;

import static utils.GlobalVariables.*;

public class MainSteps {

    public MainSteps() {

    }

    @Given("The user navigates to Bibit main page")
    public void navigateToBibit() {
        Hooks.driver.get(URL);
    }

    @When("Bibit main page is displayed")
    public void bibitMainPageIsDisplayed() {
        MainPage mainPage = new MainPage();
        mainPage.mainPageIsDisplayed();
    }

    @And("The user clicks Login button on the header")
    public void clickLoginButton() {
        MainPage mainPage = new MainPage();
        mainPage.clickLoginButton();
    }

    @Then("Log Out successful")
    public void assertLogOutSuccessful() {
        MainPage mainPage = new MainPage();
        mainPage.logOutSuccessful();
    }
}
