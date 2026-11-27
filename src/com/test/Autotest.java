package com.test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Autotest {

    public static void main() throws InterruptedException {

        //Launch browser

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://sampleapp.tricentis.com/101/index.php");

        //EnterVehicleData

        driver.findElement(By.id("nav_automobile")).click();
        new Select(driver.findElement(By.id("make"))).selectByContainsVisibleText("Audi");
        driver.findElement(By.id("engineperformance")).sendKeys("1000");
        driver.findElement(By.id("dateofmanufacture")).sendKeys("10/26/2026");
        new Select(driver.findElement(By.id("numberofseats"))).selectByIndex(3);
        new Select(driver.findElement(By.id("fuel"))).selectByVisibleText("Petrol");
        driver.findElement(By.id("listprice")).sendKeys("20000");
        driver.findElement(By.id("annualmileage")).sendKeys("10000");
        driver.findElement(By.id("nextenterinsurantdata")).click();

        //EnterInsuranceData
        driver.findElement(By.id("firstname")).sendKeys("Pradnya");
        driver.findElement(By.id("lastname")).sendKeys("gaikwad");
        driver.findElement(By.id("birthdate")).sendKeys("03/03/1999");
        //driver.findElement(By.id("gendermale")).click();
        new Select(driver.findElement(By.id("country"))).selectByContainsVisibleText("India");
        driver.findElement(By.id("zipcode")).sendKeys("412105");
        new Select(driver.findElement(By.id("occupation"))).selectByVisibleText("Employee");
        driver.findElement(By.id("bungeejumping")).sendKeys("Bungee Jumping");
        driver.findElement(By.id("nextenterproductdata")).click();

        //EnterProductData

        driver.findElement(By.id("startdate")).sendKeys("12/26/2027");
        new Select(driver.findElement(By.id("insurancesum"))).selectByIndex(2);
        new  Select(driver.findElement(By.id("meritrating"))).selectByIndex(3);
        new Select(driver.findElement(By.id("damageinsurance"))).selectByIndex(1);
        driver.findElement(By.id("EuroProtection")).sendKeys("Euro Protection");
        new Select(driver.findElement(By.id("courtesycar"))).selectByValue("No");
        driver.findElement(By.id("nextselectpriceoption")).click();

        //SelectSilver Price
        String Sprice = "227.00"; String Sclaim="No"; String Sclaimdis="No"; String Swwcover="No";

        WebElement ActSprice= driver.findElement(By.id("selectsilver_price"));
        ActSprice.getText();
        WebElement ActSclaim = driver.findElement(By.xpath("//table/tbody/tr[2]/td[2]"));
        ActSclaim.getText();
        WebElement ActSclaimdis= driver.findElement(By.xpath("//table/tbody/tr[3]/td[2]"));
        ActSclaimdis.getText();
        WebElement ActSwwcover= driver.findElement(By.xpath("//table/tbody/tr[4]/td[2]"));
        ActSwwcover.getText();

        //tc1 : Compare Silver price
        if(Sprice.equals(ActSprice)) System.out.println("Pricematched");
        if(Sclaim.equals(ActSclaim)) System.out.println("claim matched");
        if (Sclaimdis.equals(ActSclaimdis)) System.out.println("claim Discount matched");
        if(Swwcover.equals(ActSwwcover)) System.out.println("WW cover matched");

        //Select silver radio button option
        driver.findElement(By.xpath("//section[@id='pricePlans']//label[1]//span[1]")).click();

        //SelectGold price
        String Gprice = "712.00"; String Gclaim="Submit"; String Gclaimdis="2"; String Gwwcover="Limited";
        WebElement ActGprice= driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[1]/td[3]"));
        WebElement ActGclaim= driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[2]/td[3]"));
        WebElement ActGclaimdis= driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[3]/td[3]"));
        WebElement ActGwwcover= driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[4]/td[3]"));

        //tc1 : Compare Gold price
        if(Gprice.equals(ActGprice)) System.out.println("Pricematched");
        if(Gclaim.equals(ActGclaim)) System.out.println("claim matched");
        if (Gclaimdis.equals(ActGclaimdis)) System.out.println("claim Discount matched");
        if(Gwwcover.equals(ActGwwcover)) System.out.println("WW cover matched");

        //Select Gold radio button option
        driver.findElement(By.xpath("//section[@id='pricePlans']//label[2]//span[1]")).click();

        //SelectPlatinum price
        String Pprice = "1397.00"; String Pclaim="Submit"; String Pclaimdis="5"; String Pwwcover="Limited";

        WebElement ActPprice= driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[1]/td[4]"));
        WebElement ActPclaim= driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[2]/td[4]"));
        WebElement ActPclaimdis= driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[3]/td[4]"));
        WebElement ActPwwcover= driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[4]/td[4]"));

        //tc1 : Compare -Platinum price
        if(Pprice.equals(ActPprice)) System.out.println("Pricematched");
        if(Pclaim.equals(ActPclaim)) System.out.println("claim matched");
        if (Pclaimdis.equals(ActPclaimdis)) System.out.println("claim Discount matched");
        if(Pwwcover.equals(ActPwwcover)) System.out.println("WW cover matched");

        //Select Platinum radio button option
        driver.findElement(By.xpath("//section[@id='pricePlans']//label[3]//span[1]")).click();


        //SelectUltimate price
        String Uprice = "712.00"; String Uclaim="Submit"; String Uclaimdis="10"; String Uwwcover="Unlimited";

        WebElement ActUprice= driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[1]/td[5]"));
        WebElement ActUclaim= driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[2]/td[5]"));
        WebElement ActUclaimdis= driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[3]/td[5]"));
        WebElement ActUwwcover= driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[4]/td[5]"));

        //tc1 : Compare -Platinum price
        if(Uprice.equals(ActUprice)) System.out.println("Pricematched");
        if(Uclaim.equals(ActUclaim)) System.out.println("claim matched");
        if (Uclaimdis.equals(ActUclaimdis)) System.out.println("claim Discount matched");
        if(Uwwcover.equals(ActUwwcover)) System.out.println("WW cover matched");

        //Select Platinum radio button option
        driver.findElement(By.xpath("//section[@id='pricePlans']//label[3]//span[1]")).click();


        driver.findElement(By.id("nextsendquote")).click();


        //SendQuote

        driver.findElement(By.id("email")).sendKeys("pradnyag@gmail.com");
        driver.findElement(By.id("phone")).sendKeys("9860894251");
        driver.findElement(By.id("username")).sendKeys("prad12");
        driver.findElement(By.id("password")).sendKeys("Abc@123");
        driver.findElement(By.id("confirmpassword")).sendKeys("Abc@123");
        driver.findElement(By.id("sendemail")).click();

        //Test case 2: validate message

        WebElement popup= driver.findElement(By.xpath("//div[@class=\"sweet-alert showSweetAlert visible\"]"));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(70));

        wait.until(ExpectedConditions.visibilityOf(popup));

        System.out.println(driver.findElement(By.tagName("h2")).getText());

        driver.findElement(By.xpath("//button[@class=\"confirm\"]")).click();


        /*Alert alt = driver.switchTo().alert();
        System.out.println("Popup message id: " +alt.getText());
        alt.accept();*/

        //Test case 3: Go back to main pag
        Thread.sleep(2000);
        driver.findElement(By.id("backmain")).click();
















    }
}
