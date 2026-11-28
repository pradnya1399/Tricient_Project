package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class enter_sendquotedata {

    WebDriver driver;

    public  enter_sendquotedata(WebDriver driver){
        this.driver=driver;
    }

    public void send_quote(){
        //SendQuote
        driver.findElement(By.id("email")).sendKeys("pradnyag@gmail.com");
        driver.findElement(By.id("phone")).sendKeys("9860894251");
        driver.findElement(By.id("username")).sendKeys("prad12");
        driver.findElement(By.id("password")).sendKeys("Abc@123");
        driver.findElement(By.id("confirmpassword")).sendKeys("Abc@123");
        driver.findElement(By.id("sendemail")).click();
    }

    public void TC2_validate_message(){
        //Test case 2: validate message

        WebElement popup= driver.findElement(By.xpath("//div[@class=\"sweet-alert showSweetAlert visible\"]"));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(70));

        wait.until(ExpectedConditions.visibilityOf(popup));

        System.out.println(driver.findElement(By.tagName("h2")).getText());

        driver.findElement(By.xpath("//button[@class=\"confirm\"]")).click();
    }

    public void back_to_homePage() throws InterruptedException {
        //Test case 3: Go back to main pag
        Thread.sleep(2000);
        driver.findElement(By.id("backmain")).click();
    }
}
