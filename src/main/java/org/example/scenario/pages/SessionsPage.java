
package org.example.scenario2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SessionsPage {

    WebDriver driver;

    // Locators
    By closedSessions = By.xpath(
            "//button[@role='tab' and normalize-space()='الجلسات المغلقة']"
    );

    By searchSession = By.xpath(
            "//input[@placeholder='البحث برقم الجلسة أو اسم العميل...']"
    );

    By sessionNumber = By.xpath(
            "//span[normalize-space()='№ 0105']"
    );

    // Constructor
    public SessionsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Open Closed Sessions
    public void openClosedSessions() throws InterruptedException {

        driver.findElement(closedSessions).click();

        Thread.sleep(2000);
    }

    // Search Session
    public void searchSession(String customerName)
            throws InterruptedException {

        driver.findElement(searchSession).sendKeys(customerName);

        Thread.sleep(2000);
    }

    // Open Session Details
    public void openSessionDetails(String sessionNumber) {

        By session = By.xpath(
                "//tr[.//span[contains(normalize-space(),'"
                        + sessionNumber + "')]]"
        );

        driver.findElement(session).click();
    }

    // Open Session Details
    public void openSessionDetails() {

        driver.findElement(sessionNumber).click();

    }
}
