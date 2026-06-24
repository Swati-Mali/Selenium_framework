package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenSauceDemo {

    public static void main(String[] args) {

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // Open Sauce Demo website
        driver.get("https://www.saucedemo.com/");

        // Maximize browser window
        driver.manage().window().maximize();

        // Print page title
        System.out.println("Page Title: " + driver.getTitle());

        // Wait for 5 seconds (for practice only)
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Close browser
        driver.quit();
    }
}