package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import util.Log;

public class LoginPage {

    private WebDriver driver;

    @FindBy(id="Email")
    WebElement usernameTextBox;

    @FindBy(id="Password")
    WebElement passwordTextBox;

    @FindBy(css="button.login-button")
    WebElement loginButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // methods for page actions
    public void enterUsername(String username) {
        usernameTextBox.clear();
        usernameTextBox.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordTextBox.clear();
        passwordTextBox.sendKeys(password);
    }
    public void clickLogin() {
        Log.info("Clicking login button...");
        loginButton.click();
    }

}
