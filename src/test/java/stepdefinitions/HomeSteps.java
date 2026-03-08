package stepdefinitions;
import io.cucumber.java.en.*;
import pages.HomePage;

public class HomeSteps {

    public HomeSteps() {

    }

    @And("Homepage is displayed")
    public void homePageIsDisplayed() {
        HomePage homePge = new HomePage();
        homePge.homePageIsDisplayed();
    }

    @And("The user clicks Explore button")
    public void clickExploreMenu() {
        HomePage homePge = new HomePage();
        homePge.clickExploreMenu();
    }

    @And("The user clicks Profile Menu")
    public void clickProfleMenu() {
        HomePage homePge = new HomePage();
        homePge.clickProfileMenu();
    }
}
