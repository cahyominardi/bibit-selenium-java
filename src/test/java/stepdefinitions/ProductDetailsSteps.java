package stepdefinitions;

import io.cucumber.java.en.*;
import pages.ProductDetailsPage;

public class ProductDetailsSteps {

    public ProductDetailsSteps() {

    }

    @And("Product Details Page is Displayed")
    public void productDetailsPageIsDisplayed() {
        ProductDetailsPage productDetailsPage = new ProductDetailsPage();
        productDetailsPage.productDetailsPageIsDisplayed();
    }

    @And("The user clicks back button on the Product Details Page")
    public void clickBackButton() {
        ProductDetailsPage productDetailsPage = new ProductDetailsPage();
        productDetailsPage.clickBackButton();
    }
}
