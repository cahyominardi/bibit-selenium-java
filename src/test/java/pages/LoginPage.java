package pages;

import hooks.Hooks;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    public void loginPageIsDisplayed() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement loginPage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()=\"Login\"]")));
        Assert.assertTrue(loginPage.isDisplayed());
    }

    public void inputPhoneNumber(String phoneNumber) {
        Hooks.driver.findElement(By.xpath("//input")).sendKeys(phoneNumber);
        System.out.println("Phone Number is entered");
    }

    public void clickLoginButton() {
        Hooks.driver.findElement(By.xpath("//button[@data-testid=\"login-btn-login\"]")).click();
        System.out.println("Login button is entered");
    }
}
