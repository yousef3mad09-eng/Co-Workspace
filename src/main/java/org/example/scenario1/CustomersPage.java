
package org.example.scenario1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CustomersPage {

    WebDriver driver;

    // Locators
    By customersPage = By.linkText("العملاء");

    By addCustomer = By.xpath("//button[contains(.,'تسجيل عميل جديد')]");

    By customerName = By.xpath("//input[@placeholder='مثال: أحمد محمد']");

    By customerPhone = By.xpath("//input[@placeholder='01xxxxxxxxx أو +966...']");

    By customerNotes = By.xpath("//textarea[@placeholder='المشروب المفضل، الطاولة المفضلة...']");

    By saveCustomer = By.xpath("//button[contains(.,'تسجيل العميل')]");


    // Constructor
    public CustomersPage(WebDriver driver) {
        this.driver = driver;
    }


    // Open Customers Page
    public void openCustomersPage() {
        driver.findElement(customersPage).click();
    }


    // Add New Customer
    public void addCustomer(String name, String phone, String notes) {

        driver.findElement(addCustomer).click();

        driver.findElement(customerName).sendKeys(name);

        driver.findElement(customerPhone).sendKeys(phone);

        driver.findElement(customerNotes).sendKeys(notes);

        driver.findElement(saveCustomer).click();
    }
}
