package pages;

import hooks.Hooks;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class VerificationPage {

    public void verificationPageIsDisplayed() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement verificationPage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()=\"Verifikasi\"]")));
        Assert.assertTrue(verificationPage.isDisplayed());
    }

    public void inputVerificationCode(String verificationType) {
        verificationPageIsDisplayed();
        Hooks.driver.findElement(By.xpath("//div[@data-testid=\"num-1\"]"));
        Hooks.driver.findElement(By.xpath("//div[@data-testid=\"num-2\"]"));
        Hooks.driver.findElement(By.xpath("//div[@data-testid=\"num-3\"]"));
        Hooks.driver.findElement(By.xpath("//div[@data-testid=\"num-4\"]"));
        Hooks.driver.findElement(By.xpath("//div[@data-testid=\"num-5\"]"));
        Hooks.driver.findElement(By.xpath("//div[@data-testid=\"num-6\"]"));
        System.out.println("Success Input : " + verificationType);
    }

    public void clickLanjutButton() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement mainPage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()=\"Verifikasi PIN\"]")));
        Assert.assertTrue(mainPage.isDisplayed());

        Hooks.driver.findElement(By.xpath("//*[text()=\"Verifikasi PIN\"]")).click();
        System.out.println("Lanjut button is clicked");
    }
}
