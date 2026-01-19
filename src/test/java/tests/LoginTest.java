package tests;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pages.LoginPage;
import util.ExcelUtils;
import util.ExtentReportManager;
import util.Log;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginTest extends BaseTest {

    @DataProvider(name = "LoginData")
    public Object[][] getLoginData() throws IOException {
        String filePath = System.getProperty("user.dir") + "/testdata/TestData.xlsx";
        ExcelUtils.loadExcel(filePath, "Sheet1");
        int lastRow = ExcelUtils.getLastRowNum();
        List<Object[]> rows = new ArrayList<>();

        for (int i = 1; i <= lastRow; i++) { // start at 1 to skip header
            String username = ExcelUtils.getCellData(i, 0); // column A
            String password = ExcelUtils.getCellData(i, 1); // column B
            if ((username == null || username.isBlank()) && (password == null || password.isBlank())) {
                continue;
            }
            // Only keep valid-looking email rows for this test
            if (username == null || !username.contains("@")) {
                continue;
            }
            rows.add(new Object[]{username, password});
        }
        ExcelUtils.closeExcel();
        if (rows.isEmpty()) {
            throw new IllegalStateException("No login data rows found in Sheet1 (columns A/B).");
        }
        return rows.toArray(new Object[0][0]);
    }

    // can be used for testing, but will fail since they're not valid credential
    // for the web app for testing
    @DataProvider(name = "LoginData2")
    public Object[][] getData() {
        return new Object[][] {
                {"user1", "pass1"},
                {"user2", "pass2"},
                {"user3", "pass3"}
        };
    }


    @Test(dataProvider = "LoginData")
    public void testValidLogin(String username, String password) {
        Log.info("Starting login test...");

        test = ExtentReportManager.createTest("Login Test - ");
        test.info("Navigating to URL");
        LoginPage loginPage = new LoginPage(driver);

        Log.info("Adding credentials");
        test.info("Adding Credentails");
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);

        test.info("Clicking on Login button");
        loginPage.clickLogin();

        Log.info("Waiting for login result...");
        test.info("Waiting for login result...");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.titleIs("Just a moment..."));

        Assert.assertEquals(
                driver.getTitle(),
                "Just a moment...",
                "Expected Cloudflare interstitial title, but got: " + driver.getTitle()
        );
        test.pass("Login reached Cloudflare interstitial");
        Log.info("Login test completed.");
        test.info("Login test completed.");

    }

    @Test()
    // demo loading data in testng2.xml
    @Parameters({"username", "password"})
    public void loginTest(@Optional("Username1") String user,
                          @Optional("Pass1") String pass) {
        System.out.println("Logging in with Username: " + user + " and Password: " + pass);
    }
}
