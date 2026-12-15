
package org.example.scenario1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SessionPage {

    WebDriver driver;

    // Locators
    By customerDropdown = By.xpath(
            "//div[contains(.,'ابحث بالاسم أو الهاتف...')]"
    );

    By searchCustomer = By.xpath(
            "//input[@placeholder='بحث...']"
    );

    By customer = By.xpath(
            "//span[contains(text(),'يوسف عماد')]"
    );

    By startSession = By.xpath(
            "//button[contains(.,'بدء الجلسة')]"
    );

    By finishSession = By.xpath(
            "//button[contains(.,'تحصيل الفاتورة وإنهاء الجلسة')]"
    );

    By confirmFinishSession = By.xpath(
            "//button[contains(.,'تأكيد التحصيل وإنهاء الجلسة')]"
    );


    // Constructor
    public SessionPage(WebDriver driver) {
        this.driver = driver;
    }


    // Select Customer

    public void selectCustomer(String customerName) throws InterruptedException {

        driver.findElement(customerDropdown).click();

        Thread.sleep(2000);

        driver.findElement(searchCustomer).sendKeys(customerName);

        Thread.sleep(2000);

        By customer = By.xpath(
                "//span[contains(text(),'" + customerName + "')]"
        );

        driver.findElement(customer).click();
    }


    // Start Session
    public void startSession() {

        driver.findElement(startSession).click();
    }


    // Finish Session
    public void finishSession() throws InterruptedException {

        driver.findElement(finishSession).click();

        Thread.sleep(2000);

        driver.findElement(confirmFinishSession).click();
    }
    }

