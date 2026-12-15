# Co-Workspace

End-to-end test automation for **Co-Workspace**, a workspace management web application running at
https://co-workspace.tech.

The suite is written in Java with Selenium WebDriver and follows the Page Object Model: each screen of the
application gets its own class holding that screen's locators and actions, and the scenario classes drive those
pages through the flow and assert the results.

## Tech stack

- Java
- Maven project (`pom.xml`)
- Selenium WebDriver
- Page Object Model

## Project structure

```
pom.xml
src/main/java/org/example/
  Main.java                          entry point that runs the scenarios
  scenario1/
    LoginPage.java                   login form and Remember Me
    DashboardPage.java               dashboard shown after sign-in
    CustomersPage.java               add a customer, search for a customer
    SessionPage.java                 branch, available tables, start a session
  scenario2/
    Scenario2.java                   the invoice flow and its assertions
    pages/
      LoginPage2.java                sign-in for the second scenario
      DashboardPage2.java            dashboard after sign-in
      SessionsPage2.java             sessions list
      SessionDetailsPage2.java       details of one session
      InvoicesPage.java              invoice fee, tax and total checks
```

## Scenarios covered

**Scenario 1 - admin flow (16 steps).** Sign in with Remember Me, add a customer, choose the Tanta branch,
pick an available table, search for the customer, start a session, collect the invoice and sign out.

**Scenario 2 - session invoice (17 steps).** Sign in, open the closed session 0105, and verify the customer
name, the session status, the session fee, the tax, the invoice total and the payment method.

## How to run

1. Make sure Java and Maven are installed.
2. Build the project:

```
mvn clean install
```

3. Run the scenarios: open the project in IntelliJ IDEA and run `org.example.Main`.

The scenarios drive a real browser against https://co-workspace.tech, so the machine needs a browser and a
working admin account for the application.

## Deliverables

The full submission package is in [`docs/`](docs/):

| File | What it is |
| --- | --- |
| `docs/Co-Workspace-Project-Video.mp4` | 3-minute demonstration video, 1080p, narrated walkthrough of both scenarios |
| `docs/Co-Workspace-Booklet.pdf` | Project booklet, 33 pages, seven chapters |
| `docs/Co-Workspace-Presentation.pdf` | Presentation deck, 13 slides |
| `docs/Co-Workspace-Infographic.png` | One-page project infographic, 16:9 |
| `docs/Co-Workspace-Test-Cases.xlsx` | Manual and API test-case workbook, with the recorded defects |

## Documentation

The manual test cases, the API tests and the defect log are in the project booklet and in the team's
test-case workbook.

## Team

DEPI Software Testing track graduation project.

| Name | Role |
| --- | --- |
| Youssef Emad | Tester and media |
| Hatem | Team leader |
| Basmala | Tester |
| Omar | Tester |
| Mariam | Tester |

Supervisor: Dr. Mahmoud Raslan
