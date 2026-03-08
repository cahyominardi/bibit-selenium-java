package pages;

import hooks.Hooks;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    public void mainPageIsDisplayed() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement mainPage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(), 'Investasi Reksa Dana')]")));
        Assert.assertTrue(mainPage.isDisplayed());
    }

    public void clickLoginButton() {
        Hooks.driver.findElement(By.xpath("//*[text()=\"Login\"]")).click();
        System.out.println("Login button is clicked");
    }

    public void logOutSuccessful() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement mainPage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@data-testid=\"nonlogin-login-btn\"]")));
        Assert.assertTrue(mainPage.isDisplayed());
    }
}
