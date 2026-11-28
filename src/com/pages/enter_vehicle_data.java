package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class enter_vehicle_data {

    WebDriver driver;

    public enter_vehicle_data(WebDriver driver){
        this.driver = driver;
    }

    public void Enter_Vehicle_Data(){
        new Select(driver.findElement(By.id("make"))).selectByContainsVisibleText("Audi");
        driver.findElement(By.id("engineperformance")).sendKeys("1000");
        driver.findElement(By.id("dateofmanufacture")).sendKeys("10/26/2026");
        new Select(driver.findElement(By.id("numberofseats"))).selectByIndex(3);
        new Select(driver.findElement(By.id("fuel"))).selectByVisibleText("Petrol");
        driver.findElement(By.id("listprice")).sendKeys("20000");
        driver.findElement(By.id("annualmileage")).sendKeys("10000");
        driver.findElement(By.id("nextenterinsurantdata")).click();
    }



}
