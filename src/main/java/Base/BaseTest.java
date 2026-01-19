package Base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import util.EmailUtils;
import util.ExtentReportManager;
import util.Log;


public class BaseTest {

    protected WebDriver driver;
    protected static ExtentReports extent;
    protected ExtentTest test;
    private boolean keepBrowserOpen;

    @BeforeSuite
    public void setReport() {
        extent = ExtentReportManager.getReportInstance();
    }

    @AfterSuite
    public void teardownReport() {
        if (extent != null) {
            extent.flush();
        }
        String reportPath = ExtentReportManager.reportPath;
        EmailUtils.sendTestReport(reportPath);
    }

    @BeforeMethod
    public void setup() {
        Log.info("Setting up WebDriver...");
        keepBrowserOpen = Boolean.parseBoolean(System.getProperty("keepBrowserOpen", "false"));
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        Log.info("Navigating to test URL");
        driver.get("https://admin-demo.nopcommerce.com/login");
    }
    @AfterMethod
    public void teardown(ITestResult result) {

        if(result.getStatus() == ITestResult.FAILURE) {
            String screenshotPath = ExtentReportManager.captureScreenshot(driver,"LoginFailure"); //should pass in test name
            Log.info("ScreenShot Captures, PATH:" + screenshotPath);
            test.fail("Test Failed. Screenshot attached.",
                    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

        }
        if(driver != null) {
            Log.info("Closing browser...");
            driver.quit();
        }
    }
}
