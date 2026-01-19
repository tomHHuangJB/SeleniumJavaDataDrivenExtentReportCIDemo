package practice1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public class BasicScript1 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://admin-demo.nopcommerce.com/login");
        System.out.println("Loaded URL: " + driver.getCurrentUrl());
        takeScreenshot(driver, "login-loaded");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Email"))).clear();
        driver.findElement(By.id("Password")).clear();

        driver.findElement(By.id("Email")).sendKeys("admin@yourstore.com");
        driver.findElement(By.id("Password")).sendKeys("admin");
        takeScreenshot(driver, "credentials-filled");
        System.out.println(driver.findElement(By.cssSelector("button.login-button")).getText());
        driver.findElement(By.cssSelector("button.login-button")).click(); //#main > div > section > div > div.page-body > div.customer-blocks > div > form > div.buttons > button
        takeScreenshot(driver, "after-click");
        driver.quit();

    }

    private static void takeScreenshot(WebDriver driver, String label) {
        try {
            Path out = Path.of("/tmp", "basic-script1-" + label + ".png");
            Files.copy(((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath(), out, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Saved screenshot: " + out);
        } catch (Exception e) {
            System.out.println("Screenshot failed (" + label + "): " + e.getMessage());
        }
    }
}
