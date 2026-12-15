
package org.example.scenario2;

import org.example.scenario2.pages.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scenario2 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Open Website
        driver.get("https://co-workspace.tech/login");
        Thread.sleep(3000);

        // Login
        LoginPage2 loginPage = new LoginPage2(driver);

        loginPage.login("admin@test.com", "password");
        Thread.sleep(5000);

        // Dashboard
        DashboardPage2 dashboardPage = new DashboardPage2(driver);

        dashboardPage.selectTantaBranch();
        Thread.sleep(2000);

        // Open Sessions Page
        dashboardPage.openSessionsPage();
        Thread.sleep(3000);

        // Closed Sessions
        SessionsPage2 sessionsPage = new SessionsPage2(driver);

        sessionsPage.openClosedSessions();
        sessionsPage.searchSession("يوسف عماد");
        sessionsPage.openSessionDetails();

        Thread.sleep(3000);

        // Session Details
        SessionDetailsPage2 detailsPage =
                new SessionDetailsPage2(driver);

        System.out.println("Customer: " +
                detailsPage.verifyCustomer());

        System.out.println("Session Status: " +
                detailsPage.verifySessionStatus());

        System.out.println("Total Amount: " +
                detailsPage.verifyTotalAmount());

        System.out.println("Payment Method: " +
                detailsPage.verifyPaymentMethod());

        // Invoice
        InvoicesPage invoicesPage = new InvoicesPage(driver);

        System.out.println("Invoice: " +
                invoicesPage.verifyInvoice());

        System.out.println("Session Fee: " +
                invoicesPage.verifySessionFee());

        System.out.println("Tax: " +
                invoicesPage.verifyTaxAmount());

        System.out.println("Invoice Total: " +
                invoicesPage.verifyTotalAmount());

        // Back To Dashboard
        dashboardPage.goToDashboard();
        Thread.sleep(2000);

        // Logout
        dashboardPage.logout();

        Thread.sleep(2000);

        driver.quit();
    }
}
