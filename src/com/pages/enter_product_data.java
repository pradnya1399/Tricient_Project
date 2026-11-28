package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class enter_product_data {

    WebDriver driver;

    public  enter_product_data(WebDriver driver){
         this.driver=driver;
    }

    //EnterProductData
    public void EnterProductData() {
        driver.findElement(By.id("startdate")).sendKeys("12/26/2027");
        new Select(driver.findElement(By.id("insurancesum"))).selectByIndex(2);
        new Select(driver.findElement(By.id("meritrating"))).selectByIndex(3);
        new Select(driver.findElement(By.id("damageinsurance"))).selectByIndex(1);
        driver.findElement(By.id("EuroProtection")).sendKeys("Euro Protection");
        new Select(driver.findElement(By.id("courtesycar"))).selectByValue("No");
        driver.findElement(By.id("nextselectpriceoption")).click();
    }
}
