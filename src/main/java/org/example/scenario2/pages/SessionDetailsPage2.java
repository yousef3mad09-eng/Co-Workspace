
package org.example.scenario2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SessionDetailsPage2 {

    WebDriver driver;

    // Locators
    By customerName = By.xpath(
            "//p[normalize-space()='العميل']/following-sibling::p[normalize-space()='يوسف عماد']"
    );

    By sessionStatus = By.xpath(
            "//h1[@class='fi-page-title']/following-sibling::span"
    );

    By totalAmount = By.xpath(
            "//span[normalize-space()='الإجمالي المستحق']/following-sibling::span"
    );

    By paymentMethod = By.xpath(
            "//span[normalize-space()='طريقة الدفع']/following-sibling::span"
    );

    By backButton = By.xpath(
            "//button[@aria-label='رجوع']"
    );

    // Constructor
    public SessionDetailsPage2(WebDriver driver) {
        this.driver = driver;
    }

    // Verify Customer
    public boolean verifyCustomer() {
        return driver.findElement(customerName).isDisplayed();
    }

    // Verify Session Status
    public boolean verifySessionStatus() {
        return driver.findElement(sessionStatus)
                .getText().equals("مغلقة");
    }

    // Verify Total Amount
    public boolean verifyTotalAmount() {
        return driver.findElement(totalAmount)
                .getText().contains("45");
    }

    // Verify Payment Method
    public boolean verifyPaymentMethod() {
        return driver.findElement(paymentMethod)
                .getText().equals("نقدي (كاش)");
    }

    // Back Button
    public void goBack() {
        driver.findElement(backButton).click();
    }
}
