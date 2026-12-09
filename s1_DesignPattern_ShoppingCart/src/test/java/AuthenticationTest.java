
import Pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class AuthenticationTest extends BaseTest {

    private static final String PASSWORD = "secret_sauce";


    @Test
    public void tcAuth01_validLogin() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("standard_user", PASSWORD);

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "User should be redirected to Products page."
        );
    }


    @Test
    public void tcAuth02_lockedOutUser() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("locked_out_user", PASSWORD);

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Sorry, this user has been locked out."
        );
    }


    @Test
    public void tcAuth03_invalidPassword() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("standard_user", "12345");

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service"
        );
    }


    @Test
    public void tcAuth04_invalidUsername() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("12345", PASSWORD);

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service"
        );
    }


    @Test
    public void tcAuth05_invalidUsernameAndPassword() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("12335", "wrong_pass");

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service"
        );
    }


    @Test
    public void tcAuth06_emptyFields() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.clickLoginButton();

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Username is required"
        );
    }


    @Test
    public void tcAuth07_logoutAndBackButton() {

        LoginPage loginPage = new LoginPage(driver);

        // Login
        loginPage.login("standard_user", PASSWORD);

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html")
        );

        loginPage.logout();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("saucedemo.com")
        );

        driver.navigate().back();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        String error = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("h3[data-test='error']")
                )
        ).getText();

        Assert.assertEquals(
                error,
                "Epic sadface: You can only access '/inventory.html' when you are not logged in."
        );
    }



    @Test
    public void tcAuth08_performanceGlitchUser() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("performance_glitch_user", PASSWORD);

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(60));

        wait.until(
                ExpectedConditions.urlContains("inventory.html")
        );

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "Performance glitch user should login successfully."
        );
    }


    @Test
    public void tcAuth09_errorUser() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("error_user", PASSWORD);

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "Error user should be redirected to inventory page."
        );
    }


    @Test
    public void tcAuth10_visualUser() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("visual_user", PASSWORD);

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "Visual user should login successfully."
        );
    }

}
