package com.testcrafthub.pages;
import com.testcrafthub.utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    public LoginPage() {
        this.driver = DriverFactory.getDriver();
    }

    public void enterUsername(String username) {
        driver.findElement(By.id("user-name"))
              .sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(By.id("password"))
              .sendKeys(password);
    }
    public boolean isErrorMessageDisplayed() {

    return driver.findElement(
            By.cssSelector("[data-test='error']"))
            .isDisplayed();
}

    public void clickLogin() {
        driver.findElement(By.id("login-button"))
              .click();
    }

    public boolean isDashboardVisible() {
        return driver.findElement(
            By.className("inventory_list"))
            .isDisplayed();
    }
}

    

