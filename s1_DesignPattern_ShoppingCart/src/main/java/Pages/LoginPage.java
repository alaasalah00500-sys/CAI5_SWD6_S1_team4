package Pages;

import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private final Utility utility;

    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");

    private final By errorMessage =
            By.cssSelector("h3[data-test='error']");


    private final By menuButton =
            By.id("react-burger-menu-btn");

    private final By logoutButton =
            By.id("logout_sidebar_link");

    public LoginPage(WebDriver driver) {
        this.utility = new Utility(driver);
    }

    public void enterUsername(String username) {
        utility.sendKey(usernameField, username);
    }

    public void enterPassword(String password) {
        utility.sendKey(passwordField, password);
    }

    public void clickLoginButton() {
        utility.click(loginButton);
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    public String getErrorMessage() {
        return utility.getText(errorMessage);
    }

    public void logout() {
        utility.click(menuButton);
        utility.click(logoutButton);
    }
}
