package com.saucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * LoginPage - Page Object Model class for SauceDemo Login page.
 * Uses Page Factory for element initialization.
 */
public class LoginPage {

    private WebDriver driver;

    // Page Factory elements
    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "h3[data-test='error']")
    private WebElement errorMessage;

    @FindBy(className = "app_logo")
    private WebElement appLogo;

    @FindBy(className = "title")
    private WebElement productsTitle;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /**
     * Enter username in the username field.
     */
    public void enterUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    /**
     * Enter password in the password field.
     */
    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    /**
     * Click the Login button.
     */
    public void clickLogin() {
        loginButton.click();
    }

    /**
     * Perform complete login action.
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    /**
     * Check if login was successful by verifying Products page title or app logo.
     */
    public boolean isLoginSuccessful() {
        try {
            return productsTitle.isDisplayed() && productsTitle.getText().equalsIgnoreCase("Products");
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get the error message text displayed on failed login.
     */
    public String getErrorMessage() {
        try {
            return errorMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Check if error message is displayed.
     */
    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Check if we are still on the login page (login failed).
     */
    public boolean isOnLoginPage() {
        try {
            return loginButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
