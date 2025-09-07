package janitri.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import janitri.pages.LoginPage;

public class LoginTest extends BaseTest {
    private LoginPage loginPage;

    @BeforeMethod
    public void initPage() {
        loginPage = new LoginPage(driver);
    }

    @Test
    public void testLoginButtonDisabledWhenFieldsEmpty() {
        Assert.assertFalse(loginPage.isLoginButtonEnabled(), "Login button should be disabled");
    }

    @Test
    public void testInvalidLoginShowErrorMsg() {
        loginPage.enterUserId("wrongUser");
        loginPage.enterPassword("wrongPass");
        loginPage.clickLogin();
        Assert.assertTrue(loginPage.getErrorMessage().contains("Invalid Credentials"), "error message not shows");
    }

    @Test
    public void testPasswordMaskedButton() {
        loginPage.enterPassword("password123");
        loginPage.togglePasswordVisibility();
        // here check password field attribute type -> "text" vs "password"
        String fieldType = driver.findElement(By.cssSelector("#formPassword")).getAttribute("type");
        Assert.assertEquals(fieldType, "text", "Password should be visible after toggle");
    }
}

