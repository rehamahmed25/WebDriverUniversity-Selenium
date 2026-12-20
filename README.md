# WebDriverUniversity Selenium Automation Project

Final project for Software Testing, School of Artificial Intelligence & Data Management, Badr University in Assiut.

## 1. About the project

This project automates UI tests for the practice website WebDriverUniversity (https://www.webdriveruniversity.com) using Java, Selenium WebDriver, and JUnit 5. The tests apply Equivalence Partitioning (EP) and Boundary Value Analysis (BVA) where the site's visible rules allow it.

The website is a practice site intended for automation training. No real personal data, passwords, or payment details are used.

## 2. Tools and versions

| Tool | Version |
|---|---|
| Java (JDK) | 17 |
| Selenium WebDriver | 4.55.0 |
| JUnit Jupiter (JUnit 5) | 5.11.4 |
| Maven Surefire Plugin | 3.5.2 |
| IDE | Eclipse |
| Browser | Google Chrome (driver managed automatically by Selenium Manager) |

## 3. Project structure

WebDriverUniversity
├── pom.xml
├── README.md
└── src
    └── test
        └── java
            ├── ContactUsTest.java
            ├── LoginTest.java
            ├── ButtonClicksTest.java
            ├── ToDoListTest.java
            └── DropdownsTest.java


## 4. Team members and assigned features

| Member | Page / feature | Test class | Test cases | Git branch |
|---|---|---|---|---|
| Member 1: Reham | Contact Us form | ContactUsTest | TC01 to TC03 | feature/reham-contact-us |
| Member 2: Raghad | Login Portal | LoginTest | TC04 to TC06 | feature/raghad-login |
| Member 3: Zenap | Button Clicks | ButtonClicksTest | TC07 to TC09 | feature/zenap-button-clicks |
| Member 4: Rozana | To-Do List | ToDoListTest | TC10 to TC12 | feature/rozana-to-do-list |
| Member 5: Samaa | Dropdowns, Checkboxes, Radio Buttons | DropdownsTest | TC13 to TC16 | feature/samaa-dropdowns |

## 5. Test cases summary

| TC ID | Class | Scenario | Type |
|---|---|---|---|
| TC01 | ContactUsTest | Submit contact form with valid data | Positive |
| TC02 | ContactUsTest | Submit contact form with empty fields | Negative |
| TC03 | ContactUsTest | Submit contact form with invalid email | Negative |
| TC04 | LoginTest | Login with valid credentials | Positive |
| TC05 | LoginTest | Login with invalid credentials | Negative |
| TC06 | LoginTest | Login with empty fields | Negative |
| TC07 | ButtonClicksTest | Verify the three buttons are displayed | Positive |
| TC08 | ButtonClicksTest | Click a button using WebElement click | Positive |
| TC09 | ButtonClicksTest | Click a button using JavaScript click | Positive |
| TC10 | ToDoListTest | Add a new task | Positive |
| TC11 | ToDoListTest | Mark a task as completed | Positive |
| TC12 | ToDoListTest | Press ENTER with an empty task | Negative |
| TC13 | DropdownsTest | Select an option from the dropdown | Positive |
| TC14 | DropdownsTest | Select a checkbox | Positive |
| TC15 | DropdownsTest | Unselect a checkbox | Positive |
| TC16 | DropdownsTest | Select a radio button | Positive |

 6. Test design approach

- Locators: ID, Name, CSS Selector, and XPath.
- Waits: Explicit waits (WebDriverWait with ExpectedConditions) are used instead of Thread.sleep().
- Assertions:JUnit 5 assertions (assertTrue, assertFalse, assertEquals).
- Independence: Every test opens its own browser in @BeforeEach and closes it in @AfterEach, so tests can run in any order.

7. Setup

1. Install JDK 17 and Google Chrome.
2. Clone the repository:

   git clone <repository-url>
 
3. Open Eclipse and choose **File > Import > Existing Maven Projects**, then select the project folder.
4. Right-click the project and choose **Maven > Update Project** (tick Force Update).

 8. How to run the tests

From Eclipse: right-click src/test/java, then Run As > JUnit Test. To run one class, right-click it and choose the same option.

From the terminal (inside the project folder):


mvn clean test


An internet connection is required (the site is online, and Selenium Manager downloads the matching ChromeDriver).

 9. Git workflow

- One shared repository. The main branch contains the integrated, working project.
- Each member works on a feature branch named feature/member-name-page-name and does not push directly to main.
- Changes are merged into main through a Pull Request reviewed by a teammate.
- After all five merges, main is updated and the full suite is run.

 10. Repository

Repository URL: https://github.com/rehamahmed25/WebDriverUniversity-Selenium.git
