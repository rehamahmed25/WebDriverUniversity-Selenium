package com.webdriveruniversity.tests;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Alert;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.webdriveruniversity.com/Login-Portal/index.html");
    }

   
    @Test
    public void validLogin() {

        driver.findElement(By.id("text")).sendKeys("webdriver");
        driver.findElement(By.id("password")).sendKeys("webdriver123");
        driver.findElement(By.id("login-button")).click();

        Alert alert = wait.until(d -> d.switchTo().alert());

        assertEquals("validation succeeded", alert.getText());

        alert.accept();
    }


    @Test
    public void invalidLogin() {

        driver.findElement(By.id("text")).sendKeys("wronguser");
        driver.findElement(By.id("password")).sendKeys("wrongpass");
        driver.findElement(By.id("login-button")).click();

        Alert alert = wait.until(d -> d.switchTo().alert());

        assertEquals("validation failed", alert.getText());

        alert.accept();
    }


    @Test
    public void emptyLogin() {

        driver.findElement(By.id("login-button")).click();

        Alert alert = wait.until(d -> d.switchTo().alert());

        assertEquals("validation failed", alert.getText());

        alert.accept();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}