package practice1;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FirstSeleniumTest {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://selenium.dev");
        driver.quit();

        WebDriver driver1 = new FirefoxDriver();
        driver1.get("https://www.github.com");
        driver1.getTitle();
        driver1.quit();
    }
}
