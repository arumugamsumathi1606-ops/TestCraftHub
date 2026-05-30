package com.testcrafthub.stepdefinitions;
import com.testcrafthub.pages.LoginPage;
 import com.testcrafthub.utils.ConfigReader;

  import io.cucumber.java.en.Given; 
   import io.cucumber.java.en.Then; 
   import io.cucumber.java.en.When;

import org.openqa.selenium.By;
import org.testng.Assert;

import com.testcrafthub.utils.DriverFactory;

//import com.testcrafyhub.utils.ConfigReader;


public class LoginSteps {
LoginPage loginPage = new LoginPage();
 @Given("User is on the login page") 
  public void userIsOnLoginPage() 
 { 
    DriverFactory.getDriver().get(ConfigReader.getProperty("baseUrl"));
    System.out.println("Browser opened by Hooks");
  } 
  @When("User enters valid credentials")
   public void userEntersCredentials()
    { 
        loginPage.enterUsername(ConfigReader.getProperty("username"));
         loginPage.enterPassword(ConfigReader.getProperty("password"));
          loginPage.clickLogin(); 
        }
        @When("User enters invalid credentials")
public void userEntersInvalidCredentials() {

    loginPage.enterUsername("invalid_user");
    loginPage.enterPassword("invalid_password");
    loginPage.clickLogin();
}

@Then("User should see error message")
public void userShouldSeeErrorMessage() {

    Assert.assertTrue(
            loginPage.isErrorMessageDisplayed(),
            "Error message not displayed!");
}
 @Then("User should see the dashboard")
  public void userSeesDashboard() 
  { 
    Assert.assertTrue( loginPage.isDashboardVisible(), "Dashboard not visible!");

   }
 }
    
