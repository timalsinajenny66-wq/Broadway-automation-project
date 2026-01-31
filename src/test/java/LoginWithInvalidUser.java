package com.selenium.assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginWithInvalidUser {
    public static void main(String[] args) {



        WebDriver driver = new ChromeDriver();



        driver.get("https://www.saucedemo.com/");


        driver.findElement(By.id("user-name")).sendKeys("invalid_user");
        driver.findElement(By.id("password")).sendKeys("wrong_password");


        driver.findElement(By.id("login-button")).click();


        WebElement errorMsg = driver.findElement(By.cssSelector("h3[data-test='error']"));


        if (errorMsg.isDisplayed()) {
            System.out.println("✅ Test Passed: Error message displayed - " + errorMsg.getText());
        } else {
            System.out.println("❌ Test Failed: No error message shown.");
        }





    }
}




