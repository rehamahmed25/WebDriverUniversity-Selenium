package com.webdriveruniversity.tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class DropdownsTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
    }

    // TC13: Select an option from dropdown (Positive)
    @Test
    public void selectDropdown() {
        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("dropdowm-menu-1")));

        Select select = new Select(dropdown);
        select.selectByVisibleText("Python");

        assertEquals("python", select.getFirstSelectedOption().getAttribute("value"));
    }

    // TC14: Select a checkbox (Positive)
    @Test
    public void selectCheckbox() {
        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[value='option-1']")));

        if (!checkbox.isSelected()) {
            checkbox.click();
        }

        assertTrue(checkbox.isSelected());
    }

    // TC15: Unselect a checkbox (Positive)
    @Test
    public void unselectCheckbox() {
        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[value='option-1']")));

        checkbox.click();
        assertTrue(checkbox.isSelected());

        checkbox.click();
        assertFalse(checkbox.isSelected());
    }

    // TC16: Select a radio button (Positive)
    @Test
    public void selectRadioButton() {
        WebElement radio = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[value='green']")));

        radio.click();

        assertTrue(radio.isSelected());
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}