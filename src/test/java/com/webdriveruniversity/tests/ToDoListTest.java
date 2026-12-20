package com.webdriveruniversity.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ToDoListTest {

    private static final String TO_DO_URL = "https://webdriveruniversity.com/To-Do-List/index.html";
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(TO_DO_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[type='text']")));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void tc10_addNewTask_positive() {
        String newTask = "Practice Selenium TC10";
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[type='text']")));
        input.sendKeys(newTask);
        input.sendKeys(Keys.ENTER);

        By taskLocator = By.xpath("//ul/li[normalize-space()='" + newTask + "']");
        WebElement addedTask = wait.until(ExpectedConditions.visibilityOfElementLocated(taskLocator));
        Assertions.assertTrue(addedTask.isDisplayed(), "Expected newly added task to be visible.");
    }

    @Test
    void tc11_markTaskAsCompleted_positive() {
        List<WebElement> tasks = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector("ul li")));
        Assertions.assertFalse(tasks.isEmpty(), "Expected at least one task in the list.");

        WebElement firstTask = tasks.get(0);
        firstTask.click();

        wait.until(ExpectedConditions.attributeContains(firstTask, "class", "completed"));
        String classAttr = firstTask.getAttribute("class");
        Assertions.assertNotNull(classAttr);
        Assertions.assertTrue(classAttr.contains("completed"), "Expected task to have 'completed' class.");
    }

    @Test
    void tc12_pressEnterWithEmptyTask_negativeBehavior() {
        List<WebElement> beforeItems = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector("ul li")));
        int countBefore = beforeItems.size();

        WebElement input = driver.findElement(By.cssSelector("input[type='text']"));
        input.click();
        input.sendKeys(Keys.ENTER);

        wait.until(d -> d.findElements(By.cssSelector("ul li")).size() > countBefore);
        int countAfter = driver.findElements(By.cssSelector("ul li")).size();
        Assertions.assertTrue(countAfter > countBefore, "Expected observed behavior where empty ENTER adds an item.");
    }
}