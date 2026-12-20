package com.webdriveruniversity.tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class ButtonClicksTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    public void setUp() {

        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\Zienap\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        driver = new ChromeDriver();

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get("https://www.webdriveruniversity.com/Click-Buttons/index.html");
    }

    // TC07: Verify buttons are displayed
    @Test
    public void verifyButtons() {

        WebElement elementButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("button1")));

        WebElement jsButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("button2")));

        WebElement actionButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("button3")));

        assertTrue(elementButton.isDisplayed());

        assertTrue(jsButton.isDisplayed());

        assertTrue(actionButton.isDisplayed());
    }

    // TC08: Click using WebElement
    @Test
    public void elementClick() {

        wait.until(
                ExpectedConditions.elementToBeClickable(By.id("button1"))).click();

        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.tagName("body"), "Well done"));

        assertTrue(driver.getPageSource().contains("Well done"));
    }

    // TC09: Click using JavaScript
    @Test
    public void javaScriptClick() {

        WebElement button = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("button2")));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].click();", button);

        WebElement modalTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'Well I think it is')]")));

        assertTrue(modalTitle.getText().contains("Well I think it is"));
    }

    @AfterEach
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}