package com.utility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class mainpage {

    WebDriver driver;

    public  mainpage(WebDriver driver){
        this.driver=driver;
    }
    public void click_on_automobile(){
        driver.findElement(By.id("nav_automobile")).click();
    }

    public void click_on_truck(){driver.findElement(By.id("nav_truck")).click();}

    public void click_on_motor(){driver.findElement(By.id("nav_motorcycle")).click();}

    public void click_on_camper(){driver.findElement(By.id("nav_camper")).click();}

}
