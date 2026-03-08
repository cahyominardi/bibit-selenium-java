package stepdefinitions;

import io.cucumber.java.en.*;
import pages.VerificationPage;

public class VerificationSteps {

    public VerificationSteps() {

    }

    @And("Verification Page is displayed")
    public void verificationPageIsDisplayed() {
        VerificationPage verificationPage = new VerificationPage();
        verificationPage.verificationPageIsDisplayed();
    }

    @And("The user input email verification code")
    public void fillInEmailVerificationCode() {
        VerificationPage verificationPage = new VerificationPage();

        String verificationType = "Email Verification Code";
        verificationPage.inputVerificationCode(verificationType);
    }

    @And("The user input phone verification code")
    public void fillInPhoneVerificationCode() {
        VerificationPage verificationPage = new VerificationPage();

        String verificationType = "Phone Verification Code";
        verificationPage.inputVerificationCode(verificationType);
    }

    @And("The user input PIN")
    public void fillInPIN() {
        VerificationPage verificationPage = new VerificationPage();

        String verificationType = "PIN";
        verificationPage.inputVerificationCode(verificationType);
    }

    @And("The user clicks Lanjut button")
    public void clickLanjutButton() {

    }
}
