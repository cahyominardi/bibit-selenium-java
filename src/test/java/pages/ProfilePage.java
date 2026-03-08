package pages;

import hooks.Hooks;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage {

    public void profilePageIsDisplayed() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement profilePage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id=\"pull-edbbe5\"]//div[text()=\"Profil\"]")));
        Assert.assertTrue(profilePage.isDisplayed());
    }

    public void clickLogOut() {
        Hooks.driver.findElement(By.xpath("//div[@id=\"pull-edbbe5\"]//div[text()=\"Log Out\"]")).click();
        System.out.println("Log Out is clicked");
    }
}
