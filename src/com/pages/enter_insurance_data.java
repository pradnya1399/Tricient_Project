package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class enter_insurance_data {

    WebDriver driver;

    public enter_insurance_data(WebDriver driver){
        this.driver=driver;
    }
    //EnterInsuranceData
    public void EnterInsuranceData(){
        driver.findElement(By.id("firstname")).sendKeys("Pradnya");
        driver.findElement(By.id("lastname")).sendKeys("gaikwad");
        driver.findElement(By.id("birthdate")).sendKeys("03/03/1999");
        //driver.findElement(By.id("gendermale")).click();
        new Select(driver.findElement(By.id("country"))).selectByContainsVisibleText("India");
        driver.findElement(By.id("zipcode")).sendKeys("412105");
        new Select(driver.findElement(By.id("occupation"))).selectByVisibleText("Employee");
        driver.findElement(By.id("bungeejumping")).sendKeys("Bungee Jumping");
        driver.findElement(By.id("nextenterproductdata")).click();
    }

}
