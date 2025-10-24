package com.herokuapp.restfulbooker;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenElementDemo {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Navigate to a demo page
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");

        // Locate the hidden input field
        WebElement inputBox = driver.findElement(By.xpath("//input[@type='text']"));
        inputBox.sendKeys("test");

        // Try to interact with it before it’s visible
       /* try {
            inputBox.sendKeys("Hello World!");
        } catch (ElementNotInteractableException e) {
            System.out.println("Oops! Element is hidden or disabled.");
        }*/

        // Use JavaScriptExecutor to make it interactable
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].removeAttribute('disabled');", inputBox);

        // Now Selenium can type into it
        inputBox.sendKeys("Now I can type!");
        System.out.println("✅ Successfully handled hidden element.");

        driver.quit();
    }
}

