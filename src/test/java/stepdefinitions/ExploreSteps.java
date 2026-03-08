package stepdefinitions;

import io.cucumber.java.en.*;
import pages.ExplorePage;

public class ExploreSteps {

    public ExploreSteps() {

    }

    @And("Explore page is displayed")
    public void explorePageIsDisplayed() {
        ExplorePage explorePage = new ExplorePage();
        explorePage.explorePageIsDisplayed();
    }

    @And("The user searches Investment product")
    public void searchProductName() {
        ExplorePage explorePage = new ExplorePage();

        String productName = "Simas Danamas Saham";
        explorePage.searchProductName(productName);
    }

    @And("The user clicks back button on the Explore Page")
    public void clickBackButton() {

    }
}
