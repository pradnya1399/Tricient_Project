package com.test;


import com.pages.*;
import com.utility.base;
import com.utility.mainpage;
import org.jetbrains.annotations.TestOnly;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;
@Test
public class Autotest {
    base b = new base();

    mainpage m ;
    packageselection Ps;
    enter_sendquotedata Es;
    enter_insurance_data Ei;
    enter_vehicle_data Ev;
    enter_product_data Ep;

    @BeforeTest
    public void open_browser(){
        b.launch_browser();

        m  = new mainpage(b.getDriver());
        Ps= new packageselection(b.getDriver());
        Es= new enter_sendquotedata(b.getDriver());
        Ei= new enter_insurance_data(b.getDriver());
        Ev = new enter_vehicle_data(b.getDriver());
        Ep= new enter_product_data(b.getDriver());

        m.click_on_automobile();
    }

    @AfterTest
    public void closebrowser(){
        b.close_browser();
    }

    @Test
    public void getData(){
        Ev.Enter_Vehicle_Data();
        Ei.EnterInsuranceData();
        Ep.EnterProductData();
    }

    @Test(dependsOnMethods = "getData")
    public void test_silver() throws InterruptedException {
        Ps.SelectSilver_price();
        Ps.silver_button_select();
        Ps.click_on_sendquote();
        Es.send_quote();
        Es.TC2_validate_message();
        Es.back_to_homePage();
    }

    @Test(dependsOnMethods = "getData")
    public void test_gold() throws InterruptedException {
        Ps.selectGold_price();
        Ps.gold_button_select();
        Ps.click_on_sendquote();
        Es.send_quote();
        Es.TC2_validate_message();
        Es.back_to_homePage();
    }

    @Test(dependsOnMethods = "getData")
    public void test_platinum() throws InterruptedException {
        Ps.Select_platinum_price();
        Ps.platinum_button_select();
        Ps.click_on_sendquote();
        Es.send_quote();
        Es.TC2_validate_message();
        Es.back_to_homePage();
    }

    @Test(dependsOnMethods = "getData")
    public void test_ultimate() throws InterruptedException {
        Ps.SelectUltimate_price();
        Ps.ultimate_button_select();
        Ps.click_on_sendquote();
        Es.send_quote();
        Es.TC2_validate_message();
        Es.back_to_homePage();
    }


}