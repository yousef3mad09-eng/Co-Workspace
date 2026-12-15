
package org.example.scenario1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class DashboardPage {

    WebDriver driver;

    // Locators
    By dashboard = By.linkText("لوحة التحكم");
    By branch = By.cssSelector("select.fi-select");

    By openSession = By.xpath("//button[contains(.,'فتح جلسة')]");
    // Logout Locators
    By logoutButton = By.xpath("//span[normalize-space()='تسجيل الخروج']");




    // Constructor
    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }
    // Return to Dashboard
    public void goToDashboard() {
        driver.findElement(dashboard).click();
    }

    // Select Tanta Branch
    public void selectTantaBranch() {

        Select selectBranch = new Select(driver.findElement(branch));

        selectBranch.selectByValue("4");
    }

    // Open Session
    public void openSession() {

        driver.findElement(openSession).click();
    }



    // Logout Method
    public void logout() throws InterruptedException {

        Thread.sleep(2000);

        driver.findElement(logoutButton).click();

    }

    }

