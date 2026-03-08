package pages;

import hooks.Hooks;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetailsPage {

    public void productDetailsPageIsDisplayed() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement productDetailsPage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@type=\"headline18b\"]")));
        Assert.assertTrue(productDetailsPage.isDisplayed());
    }

    public void clickBackButton() {
        Hooks.driver.findElement(By.xpath("//div[@role=\"button\"]/child::*[@xmlns]")).click();
        System.out.println("Back button is clicked");
    }
}
