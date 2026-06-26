# SauceDemo Test Automation

Automated testing project for https://www.saucedemo.com/ built using Java, Selenium WebDriver and TestNG.

## What's Used
- Java 11, Maven, Selenium WebDriver 4, TestNG, ExtentReports

## What's Tested
- Login (valid, invalid, locked user, 6 edge cases)
- Dashboard (title, URL, UI elements)
- Add to Cart and Logout flows

## How to Run
1. Import project in Eclipse as Maven Project
2. Right-click `testng.xml` → Run As → TestNG Suite
3. Or run `mvn clean test` from terminal

## After Running
- HTML report gets saved in `reports/ExtentReport.html`
- Screenshots of failed tests go to `screenshots/` folder

## Notes
- Chrome needed, driver downloads automatically
- Credentials used: standard_user / secret_sauce
