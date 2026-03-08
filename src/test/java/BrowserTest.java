import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserTest {

    public static void main(String[] args) throws InterruptedException {
        // Selenium Manager automatically handles the driver setup
        WebDriver driver = new ChromeDriver();

        driver.get("https://bibit.id/");

        Thread.sleep(3000);

        // Always close your browser when finished
        driver.quit();
    }
}
