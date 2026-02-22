package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class App 
{
    public static void main( String[] args )
    {
        // 1. Manually point to the driver you installed via 'sudo apt'
        System.setProperty("webdriver.chrome.driver", "/usr/bin/chromedriver");

        // 2. Set options for ARM Linux / Chromium
        ChromeOptions options = new ChromeOptions();
        options.setBinary("/usr/bin/chromium-browser"); // Points to Chromium            // Runs without a window
        options.addArguments("--no-sandbox");           // Required for many Linux environments
        options.addArguments("--disable-dev-shm-usage"); // Prevents memory crashes in containers

        // 3. Start the driver with these specific settings
        WebDriver driver = new ChromeDriver(options);

        // --- Your original logic starts here ---
        driver.get("https://www.saucedemo.com/");
        
        // Note: .maximize() might act weird in headless mode, but we can keep it
        // driver.manage().window().maximize(); 

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Print something to prove it worked!
        System.out.println("Login button clicked! Current URL is: " + driver.getCurrentUrl());
        try {
    Thread.sleep(10000); 
} catch (InterruptedException e) {
    e.printStackTrace();
}

driver.quit();
    }
}
