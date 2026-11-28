package com.utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class base {

    WebDriver driver;

    //Launch browser
    public void launch_browser(){
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://sampleapp.tricentis.com/101/index.php");
    }

    public WebDriver getDriver() {
        return driver;
    }

    public void close_browser(){
        driver.quit();
    }
}
