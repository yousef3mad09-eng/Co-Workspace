package org.example.scenario1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    // Locators
    By email = By.cssSelector("input[type='email']");
    By password = By.cssSelector("input[type='password']");
    By rememberMe = By.cssSelector("input.fi-checkbox");
    By loginButton = By.cssSelector("button.fi-btn-primary");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Login Method
    public void login(String userEmail, String userPassword) {

        driver.findElement(email).sendKeys(userEmail);
        driver.findElement(password).sendKeys(userPassword);

        if (!driver.findElement(rememberMe).isSelected()) {
            driver.findElement(rememberMe).click();
        }

        driver.findElement(loginButton).click();
    }
}