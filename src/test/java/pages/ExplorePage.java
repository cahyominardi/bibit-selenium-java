package pages;

import hooks.Hooks;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExplorePage {

    public void explorePageIsDisplayed() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement explorePage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()=\"Explore\"]")));
        Assert.assertTrue(explorePage.isDisplayed());
    }

    public void searchProductName(String productName) {
        inputProductName(productName);
        clickProductName(productName);
    }

    public void inputProductName(String productName) {
        Hooks.driver.findElement(By.xpath("//input[@role=\"presentation\"]")).sendKeys(productName);
        System.out.println("Product name is entered");
    }

    public void clickProductName(String productName) {
        Hooks.driver.findElement(By.xpath("//div[text()=\"" + productName +"\"]"));
        System.out.println(productName + " is clicked");
    }

    public void clickBackButton() {
        Hooks.driver.findElement(By.xpath("//div[@data-testid=\"back-btn\"]")).click();
        System.out.println("Back button is clicked");
    }
}
