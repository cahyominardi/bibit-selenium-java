package pages;

import hooks.Hooks;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    public void homePageIsDisplayed() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement homePage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id=\"pull-8baed1\"]//div[text()=\"Nilai Portofolio\"]")));
        Assert.assertTrue(homePage.isDisplayed());
    }

    public void clickExploreMenu() {
        Hooks.driver.findElement(By.xpath("//div[@data-testid=\"tabbar-explore\"]")).click();
        System.out.println("Explore menu is clicked");
    }

    public void clickProfileMenu() {
        Hooks.driver.findElement(By.xpath("//div[@data-testid=\"tabbar-profile\"]"));
        System.out.println("Profile menu is clicked");
    }
}
