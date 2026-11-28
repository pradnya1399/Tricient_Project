package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class packageselection {

    WebDriver driver;

    public packageselection(WebDriver driver){
        this.driver=driver;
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

}
