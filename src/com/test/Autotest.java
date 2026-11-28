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

import java.time.Duration;

public class Autotest {

    //WebDriver driver;


    public static void main() throws InterruptedException {

        base b = new base();
        b.launch_browser();

        mainpage m =new mainpage(b.getDriver());
        enter_insurance_data Ei = new enter_insurance_data(b.getDriver());
        enter_product_data Ep= new enter_product_data(b.getDriver());
        enter_vehicle_data Ev = new enter_vehicle_data(b.getDriver());
        enter_sendquotedata Es= new enter_sendquotedata(b.getDriver());
        packageselection Ps= new packageselection(b.getDriver());

        m.click_on_automobile();
        Ev.Enter_Vehicle_Data();
        Ei.EnterInsuranceData();
        Ep.EnterProductData();
        Ps.SelectSilver_price();
        Ps.silver_button_select();
        Ps.click_on_sendquote();
        Es.send_quote();
        Es.TC2_validate_message();
        Es.back_to_homePage();
        b.close_browser();


    }
}