package stepdefinitions;
import io.cucumber.java.en.*;
import pages.ProfilePage;

public class ProfileSteps {

    public ProfileSteps() {

    }

    @And("Profile menu is displayed")
    public void profilePageIsDisplayed() {
        ProfilePage profilePage = new ProfilePage();
        profilePage.profilePageIsDisplayed();
    }

    @And("The user clicks Log Out")
    public void clickLogOut() {
        ProfilePage profilePage = new ProfilePage();
        profilePage.clickLogOut();
    }
}
