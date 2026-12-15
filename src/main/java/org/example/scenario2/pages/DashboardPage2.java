
package org.example.scenario2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class DashboardPage2 {

    WebDriver driver;

    // Locators
    By dashboard = By.linkText("لوحة التحكم");
    By branch = By.cssSelector("select.fi-select");
    By sessionsPage = By.linkText("الجلسات");
    By logoutButton = By.xpath("//span[normalize-space()='تسجيل الخروج']");

    // Constructor
    public DashboardPage2(WebDriver driver) {
        this.driver = driver;
    }

    // Select Tanta Branch
    public void selectTantaBranch() {

        Select selectBranch = new Select(driver.findElement(branch));

        selectBranch.selectByValue("4");
    }

    // Open Sessions Page
    public void openSessionsPage() {
        driver.findElement(sessionsPage).click();
    }

    // Logout Method
    public void logout() {
        driver.findElement(logoutButton).click();
    }

    // Back To Dashboard
    public void goToDashboard() {
        driver.findElement(dashboard).click();
    }
}
