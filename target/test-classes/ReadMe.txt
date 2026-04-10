-------------------------
Trivago Hotel Automation
-------------------------
A Java-based automation framework using Selenium WebDriver and TestNG to automate hotel availability and pricing searches on Trivago.

Project Overview
-----------------
This project automates the end-to-end flow of searching for hotels in a specific city, selecting dynamic dates for the following week, configuring guest/room requirements, and sorting the results by rating.

Key Features:
-------------
Page Object Model (POM): Organized structure separating page logic from test scripts.
Dynamic Dates: Automatically calculates check-in and check-out dates for 7 and 8 days from the current date.
Data-Driven: Configures search parameters via an external .properties file.
Cross-Browser: Supports Chrome, Firefox, Edge, and Safari via TestNG parameters.
Explicit Waits: Uses `WebDriverWait` for stable synchronization with dynamic web elements.


Project Structure
-----------------
page_objects: Contains locators and actions for the Home Page and Results Page.
test_cases: Contains the TestNG test scripts and the Base Setup class.
utilities: Contains the ConfigReader to handle external data input.
trivago_config.properties: The central file for managing test data (City, Adults, Rooms, etc.).

Setup & Configuration
----------------------
1.Prerequisites: Install Java JDK 11 or higher.
  Add Selenium WebDriver and TestNG dependencies to your project.
2.Configuration: Open 'src/test/resources/trivago_config.properties'.
  Update the values for `City`, `Adult_count`, and `ChildrenAges` as needed.
3.Execution: Run the project using the `testng.xml` file to trigger the cross-browser suite.

Automation Steps
----------------
1. Navigate to [trivago.in](https://www.trivago.in/).
2. Enter the destination city (e.g., Mumbai).
3. Select check-in and check-out dates for the upcoming week.
4. Set the number of adults, rooms, and children (including specific ages).
5. Click Search and Sort results by **"Rating only"**.
6. Fetch and print the list of hotel prices.
7. Verify that hotel ratings appear in descending order.
