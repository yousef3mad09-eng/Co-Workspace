
package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.example.scenario1.LoginPage;
import org.example.scenario1.DashboardPage;
import org.example.scenario1.CustomersPage;
import org.example.scenario1.SessionPage;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Open Website
        driver.get("https://co-workspace.tech/login");

        Thread.sleep(5000);

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("admin@test.com", "password");

        Thread.sleep(5000);

        // Add Customer
        CustomersPage customersPage = new CustomersPage(driver);
        customersPage.openCustomersPage();

        Thread.sleep(2000);

        customersPage.addCustomer(
                "يوسف عماد",
                "01012345678",
                "المشروب المفضل: نسكافيه"
        );

        Thread.sleep(3000);

        // Dashboard
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.goToDashboard();

        Thread.sleep(3000);

        dashboardPage.selectTantaBranch();

        Thread.sleep(3000);

        dashboardPage.openSession();

        Thread.sleep(2000);

        // Session
        SessionPage sessionPage = new SessionPage(driver);

        sessionPage.selectCustomer("يوسف عماد");

        Thread.sleep(2000);

        sessionPage.startSession();

        Thread.sleep(3000);

        sessionPage.finishSession();

        Thread.sleep(3000);
        // Return to Dashboard
        dashboardPage.goToDashboard();
        Thread.sleep(3000);


        // Logout
        dashboardPage.logout();

        Thread.sleep(2000);

// Close Browser
        driver.quit();


    }
}

