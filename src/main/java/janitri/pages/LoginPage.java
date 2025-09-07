package janitri.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    //private By userIdField = By.id("username");
    //private By passwordField = By.id("password");
    //private By loginButton = By.id("login-button");
   // private By eyeIcon = By.xpath("//button[@aria-label='Toggle password visibility']");
   // private By errorMessage = By.xpath("//div[@class='error-message']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUserId(String userId) {
        driver.findElement(By.cssSelector("#formEmail")).sendKeys(userId);
    }

    public void enterPassword(String password) {
        driver.findElement(By.cssSelector("#formPassword")).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
    }

    public boolean isLoginButtonEnabled() {
        return driver.findElement(By.xpath("//button[@type=\"submit\"]")).isEnabled();
    }

    public void togglePasswordVisibility() {
        driver.findElement(By.cssSelector(".passowrd-visible")).click();
    }

    public String getErrorMessage() {
        return driver.findElement(By.xpath("//p[text()=\"Invalid Credentials\"]")).getText();
    }
}
