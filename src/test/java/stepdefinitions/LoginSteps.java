package stepdefinitions;

import io.cucumber.java.en.And;
import pages.LoginPage;
import static utils.GlobalVariables.*;

public class LoginSteps {

    public LoginSteps() {

    }

    @And("Login Page is displayed")
    public void loginPageIsDisplayed() {
        LoginPage loginPage = new LoginPage();
        loginPage.loginPageIsDisplayed();
    }

    @And("The user input phone number")
    public void fillInPhoneNumber() {
        LoginPage loginPage = new LoginPage();
        loginPage.inputPhoneNumber(phoneNumber);
    }

    @And("The user clicks Login button")
    public void clickLoginButton() {
        LoginPage loginPage = new LoginPage();
        loginPage.clickLoginButton();
    }
}
