
package org.example.scenario2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InvoicesPage {

    WebDriver driver;

    // Locators
    By invoiceTitle = By.xpath(
            "//h2[contains(.,'دفتر الفاتورة #105')]"
    );

    By sessionFee = By.xpath(
            "//span[normalize-space()='رسوم الجلسة']/following-sibling::span"
    );

    By taxAmount = By.xpath(
            "//span[normalize-space()='الضريبة (50%)']/following-sibling::span"
    );

    By totalAmount = By.xpath(
            "//span[normalize-space()='الإجمالي المستحق']/following-sibling::span"
    );

    // Constructor
    public InvoicesPage(WebDriver driver) {
        this.driver = driver;
    }

    // Verify Invoice
    public boolean verifyInvoice() {
        return driver.findElement(invoiceTitle).isDisplayed();
    }

    // Verify Session Fee
    public boolean verifySessionFee() {
        return driver.findElement(sessionFee)
                .getText().contains("30");
    }

    // Verify Tax
    public boolean verifyTaxAmount() {
        return driver.findElement(taxAmount)
                .getText().contains("15");
    }

    // Verify Total
    public boolean verifyTotalAmount() {
        return driver.findElement(totalAmount)
                .getText().contains("45");
    }
}
