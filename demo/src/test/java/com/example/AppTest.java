package com.example;

import static org.junit.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.net.URL;
import java.net.MalformedURLException;

import org.junit.Test;
import org.openqa.selenium.remote.RemoteWebDriver;

/**
 * Unit test for simple App.
 */
public class AppTest 
{
    
    @Test
    public void shouldAnswerWithTrue() throws InterruptedException, MalformedURLException
    {
        WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444"), new ChromeOptions());
        driver.get("https://adactinhotelapp.com");

        driver.findElement(By.id("username")).sendKeys("vasuvespag");
        driver.findElement(By.id("password")).sendKeys("Vasu1234");
        driver.findElement(By.id("login")).click();

        Thread.sleep(3000);

        driver.quit();
    }
}
