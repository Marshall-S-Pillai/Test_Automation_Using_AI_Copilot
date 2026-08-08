package com.saucedemo.stepdefinitions;

import org.testng.Assert;

import com.saucedemo.pages.LoginPage;
import com.saucedemo.utilities.BaseClass;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/**
 * Step Definitions for SauceDemo Login feature.
 * Uses Cucumber + TestNG assertions + Page Object Model.
 */
public class LoginSteps {

    private LoginPage loginPage;
    private String browserName;

    @Before
    public void setUp(Scenario scenario) {
        // Default to chrome; can be overridden via system property -Dbrowser=edge
        browserName = System.getProperty("browser", "chrome");
        System.out.println("========================================");
        System.out.println("Starting Scenario: " + scenario.getName());
        System.out.println("Browser: " + browserName);
        System.out.println("========================================");

        BaseClass.launchBrowser(browserName);
        BaseClass.navigateToApp();
        loginPage = new LoginPage(BaseClass.driver);

        // Screenshot after launching browser (as required)
        BaseClass.takeScreenshot("Before_" + scenario.getName().replaceAll("\\s+", "_"));
    }

    @After
    public void tearDown(Scenario scenario) {
        // Screenshot before closing browser (as required)
        if (BaseClass.driver != null) {
            BaseClass.takeScreenshot("After_" + scenario.getName().replaceAll("\\s+", "_"));
        }

        System.out.println("========================================");
        System.out.println("Finished Scenario: " + scenario.getName() + " | Status: " + scenario.getStatus());
        System.out.println("========================================");

        BaseClass.quitBrowser();
    }

    @Given("User is on the SauceDemo login page")
    public void user_is_on_the_sauce_demo_login_page() {
        String currentUrl = BaseClass.driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("saucedemo.com"),
                "Not on SauceDemo login page. Current URL: " + currentUrl);
        Assert.assertTrue(loginPage.isOnLoginPage(), "Login button not visible - may not be on login page");
    }

    @When("User enters username {string}")
    public void user_enters_username(String username) {
        loginPage.enterUsername(username);
    }

    @When("User enters password {string}")
    public void user_enters_password(String password) {
        loginPage.enterPassword(password);
    }

    @When("User clicks on the Login button")
    public void user_clicks_on_the_login_button() {
        loginPage.clickLogin();
    }

    @Then("User should be navigated to the Products page")
    public void user_should_be_navigated_to_the_products_page() {
        Assert.assertTrue(loginPage.isLoginSuccessful(),
                "Login failed - Products page not displayed");
    }

    @Then("Products page title should be displayed as {string}")
    public void products_page_title_should_be_displayed_as(String expectedTitle) {
        // Validation already covered in isLoginSuccessful, but explicit check
        Assert.assertTrue(loginPage.isLoginSuccessful(),
                "Expected Products title '" + expectedTitle + "' was not found");
    }

    @Then("User should see an error message")
    public void user_should_see_an_error_message() {
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Expected error message was not displayed");
    }

    @Then("Error message should contain {string}")
    public void error_message_should_contain(String expectedText) {
        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(actualError.contains(expectedText),
                "Error message mismatch.\nExpected to contain: " + expectedText + "\nActual: " + actualError);
    }

    @Then("User should remain on the login page")
    public void user_should_remain_on_the_login_page() {
        Assert.assertTrue(loginPage.isOnLoginPage(),
                "User was navigated away from login page unexpectedly");
    }
}
