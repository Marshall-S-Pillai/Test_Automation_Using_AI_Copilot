@Login
Feature: SauceDemo Login Functionality
  As a user of SauceDemo application
  I want to login with valid and invalid credentials
  So that I can access or be restricted from the inventory page

  Background:
    Given User is on the SauceDemo login page

  @ValidLogin @Smoke
  Scenario: Login with valid credentials
    When User enters username "standard_user"
    And User enters password "secret_sauce"
    And User clicks on the Login button
    Then User should be navigated to the Products page
    And Products page title should be displayed as "Products"

  @InvalidLogin @Negative
  Scenario: Login with invalid credentials
    When User enters username "invalid_user"
    And User enters password "wrong_password"
    And User clicks on the Login button
    Then User should see an error message
    And Error message should contain "Username and password do not match"
    And User should remain on the login page

  @LockedUser @Negative
  Scenario: Login with locked out user
    When User enters username "locked_out_user"
    And User enters password "secret_sauce"
    And User clicks on the Login button
    Then User should see an error message
    And Error message should contain "Sorry, this user has been locked out"
