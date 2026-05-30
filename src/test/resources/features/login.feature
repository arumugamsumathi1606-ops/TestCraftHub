Feature: Login functionality for SauceDemo
Scenario: Successful login with valid credentials
  Given User is on the login page
  When User enters valid credentials
  Then User should see the dashboard

  Scenario: Login with invalid credentials
    Given User is on the login page
    When User enters invalid credentials
    Then User should see error message