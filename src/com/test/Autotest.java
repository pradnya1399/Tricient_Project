package com.test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Autotest {

    WebDriver driver;

    //Launch browser
    public void launch_browser(){
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://sampleapp.tricentis.com/101/index.php");
    }

    public void click_on_automobile(){
        driver.findElement(By.id("nav_automobile")).click();
    }

    //EnterVehicleData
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

    //SelectSilver Price
    public void SelectSilver_price() {
        String Sprice = "227.00";
        String Sclaim = "No";
        String Sclaimdis = "No";
        String Swwcover = "No";

        WebElement ActSprice = driver.findElement(By.id("selectsilver_price"));
        WebElement ActSclaim = driver.findElement(By.xpath("//table/tbody/tr[2]/td[2]"));
        WebElement ActSclaimdis = driver.findElement(By.xpath("//table/tbody/tr[3]/td[2]"));
        WebElement ActSwwcover = driver.findElement(By.xpath("//table/tbody/tr[4]/td[2]"));

        //tc1 : Compare Silver price
        System.out.println("......Comparing silver pricing.......");
        if (Sprice.equals(ActSprice.getText())) System.out.println("Pricematched");
        if (Sclaim.equals(ActSclaim.getText())) System.out.println("claim matched");
        if (Sclaimdis.equals(ActSclaimdis.getText())) System.out.println("claim Discount matched");
        if (Swwcover.equals(ActSwwcover.getText())) System.out.println("WW cover matched");
    }

    public void silver_button_select(){
        //Select silver radio button option
        driver.findElement(By.xpath("//section[@id='pricePlans']//label[1]//span[1]")).click();
    }

    //SelectGold price
    public void selectGold_price(){

        String Gprice = "669.00";
        String Gclaim="Submit";
        String Gclaimdis="2";
        String Gwwcover="Limited";

        WebElement ActGprice= driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[1]/td[3]"));
        WebElement ActGclaim= driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[2]/td[3]"));
        WebElement ActGclaimdis= driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[3]/td[3]"));
        WebElement ActGwwcover= driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[4]/td[3]"));

        //tc1 : Compare Gold price
        System.out.println("......Comparing gold pricing.......");
        if(Gprice.equals(ActGprice.getText())) System.out.println("Pricematched");
        if(Gclaim.equals(ActGclaim.getText())) System.out.println("claim matched");
        if (Gclaimdis.equals(ActGclaimdis.getText())) System.out.println("claim Discount matched");
        if(Gwwcover.equals(ActGwwcover.getText())) System.out.println("WW cover matched");
    }

    public void gold_button_select(){
        //Select Gold radio button option
        driver.findElement(By.xpath("//section[@id='pricePlans']//label[2]//span[1]")).click();
    }

    //SelectPlatinum price
    public void Select_platinum_price() {
        String Pprice = "1,313.00";
        String Pclaim = "Submit";
        String Pclaimdis = "5";
        String Pwwcover = "Limited";

        WebElement ActPprice = driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[1]/td[4]"));
        WebElement ActPclaim = driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[2]/td[4]"));
        WebElement ActPclaimdis = driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[3]/td[4]"));
        WebElement ActPwwcover = driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[4]/td[4]"));

        //tc1 : Compare -Platinum price
        System.out.println("......Comparing platinum pricing.......");
        if (Pprice.equals(ActPprice.getText())) System.out.println("Pricematched");
        if (Pclaim.equals(ActPclaim.getText())) System.out.println("claim matched");
        if (Pclaimdis.equals(ActPclaimdis.getText())) System.out.println("claim Discount matched");
        if (Pwwcover.equals(ActPwwcover.getText())) System.out.println("WW cover matched");
    }

    public void platinum_button_select(){
        //Select Platinum radio button option
        driver.findElement(By.xpath("//section[@id='pricePlans']//label[3]//span[1]")).click();
    }

    //SelectUltimate price
    public void SelectUltimate_price() {
        String Uprice = "2,502.00";
        String Uclaim = "Submit";
        String Uclaimdis = "10";
        String Uwwcover = "Unlimited";

        WebElement ActUprice = driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[1]/td[5]"));
        //System.out.println(ActUprice.getText());
        WebElement ActUclaim = driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[2]/td[5]"));
        WebElement ActUclaimdis = driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[3]/td[5]"));
        WebElement ActUwwcover = driver.findElement(By.xpath("//table[@id=\"priceTable\"]/tbody/tr[4]/td[5]"));

        //tc1 : Compare -Ultimate price
        System.out.println("......Comparing Ultimate pricing.......");
        if (Uprice.equals(ActUprice.getText())) System.out.println("Pricematched");
        if (Uclaim.equals(ActUclaim.getText())) System.out.println("claim matched");
        if (Uclaimdis.equals(ActUclaimdis.getText())) System.out.println("claim Discount matched");
        if (Uwwcover.equals(ActUwwcover.getText())) System.out.println("WW cover matched");
    }

    public void ultimate_button_select(){
        //Select Platinum radio button option
        driver.findElement(By.xpath("//section[@id='pricePlans']//label[4]//span[1]")).click();
    }

    public void click_on_sendquote(){
        driver.findElement(By.id("nextsendquote")).click();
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

        /*Alert alt = driver.switchTo().alert();
        System.out.println("Popup message id: " +alt.getText());
        alt.accept();*/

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

    public void close_browser(){
        driver.quit();
    }

    public static void main() throws InterruptedException {
        System.out.println("....Silver...\n");
        Autotest stest= new Autotest();
        stest.launch_browser();
        stest.click_on_automobile();
        stest.Enter_Vehicle_Data();
        stest.EnterInsuranceData();
        stest.EnterProductData();
        stest.SelectSilver_price();
        stest.silver_button_select();
        stest.click_on_sendquote();
        stest.send_quote();
        stest.TC2_validate_message();
        stest.back_to_homePage();
        stest.close_browser();

        System.out.println("....Gold...\n");

        Autotest gtest= new Autotest();
        gtest.launch_browser();
        gtest.click_on_automobile();
        gtest.Enter_Vehicle_Data();
        gtest.EnterInsuranceData();
        gtest.EnterProductData();
        gtest.selectGold_price();
        gtest.gold_button_select();
        gtest.click_on_sendquote();
        gtest.send_quote();
        gtest.TC2_validate_message();
        gtest.back_to_homePage();
        gtest.close_browser();

        System.out.println("....platinum...\n");

        Autotest ptest= new Autotest();
        ptest.launch_browser();
        ptest.click_on_automobile();
        ptest.Enter_Vehicle_Data();
        ptest.EnterInsuranceData();
        ptest.EnterProductData();
        ptest.Select_platinum_price();
        ptest.platinum_button_select();
        ptest.click_on_sendquote();
        ptest.send_quote();
        ptest.TC2_validate_message();
        ptest.back_to_homePage();
        ptest.close_browser();

        System.out.println("....Ultimate...\n");

        Autotest utest= new Autotest();
        utest.launch_browser();
        utest.click_on_automobile();
        utest.Enter_Vehicle_Data();
        utest.EnterInsuranceData();
        utest.EnterProductData();
        utest.SelectUltimate_price();
        utest.ultimate_button_select();
        utest.click_on_sendquote();
        utest.send_quote();
        utest.TC2_validate_message();
        utest.back_to_homePage();
        utest.close_browser();
    }
}