package com.webdriveruniversity.tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class ContactUsTest {

  WebDriver driver;
  WebDriverWait wait;

  @BeforeEach
  public void setUp() {
      driver = new ChromeDriver();
      wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      driver.get("https://www.webdriveruniversity.com/Contact-Us/contactus.html");
  }


  @Test
  public void validContactForm() {

      driver.findElement(By.name("first_name")).sendKeys("Reham");
      driver.findElement(By.name("last_name")).sendKeys("Ahmed");
      driver.findElement(By.name("email")).sendKeys("reham@example.com");
      driver.findElement(By.name("message")).sendKeys("This is a test message");

      driver.findElement(By.cssSelector("input[type='submit']")).click();

      wait.until(ExpectedConditions.textToBePresentInElementLocated(
              By.tagName("body"), "Thank You"));

      assertTrue(driver.getPageSource().contains("Thank You"));
  }

  
  
  
 
  @Test
  public void emptyContactForm() {

      driver.findElement(By.cssSelector("input[type='submit']")).click();

      wait.until(ExpectedConditions.textToBePresentInElementLocated(
              By.tagName("body"), "Error"));
      
      assertTrue(driver.getPageSource().contains("Error"));
  }


  @Test
  public void invalidEmail() {

      driver.findElement(By.name("first_name")).sendKeys("Reham");
      driver.findElement(By.name("last_name")).sendKeys("Ahmed");
      driver.findElement(By.name("email")).sendKeys("invalid-email");
      driver.findElement(By.name("message")).sendKeys("Testing invalid email");

      driver.findElement(By.cssSelector("input[type='submit']")).click();

      wait.until(ExpectedConditions.textToBePresentInElementLocated(
              By.tagName("body"), "Error"));

      assertTrue(driver.getPageSource().contains("Error"));
  }

  @AfterEach
  public void tearDown() {
      if (driver != null) {
          driver.quit();
      }
  }
}
