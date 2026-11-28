package com.test;

import com.pages.enter_sendquotedata;
import com.pages.packageselection;
import com.utility.base;

public class Trucktest {

    base b = new base();

    packageselection Ps= new packageselection(b.getDriver());
    enter_sendquotedata Es= new enter_sendquotedata(b.getDriver());


    public void test_silver() throws InterruptedException {
        Ps.SelectSilver_price();
        Ps.silver_button_select();
        Ps.click_on_sendquote();
        Es.send_quote();
        Es.TC2_validate_message();
        Es.back_to_homePage();
    }


    public void test_gold() throws InterruptedException {
        Ps.selectGold_price();
        Ps.gold_button_select();
        Ps.click_on_sendquote();
        Es.send_quote();
        Es.TC2_validate_message();
        Es.back_to_homePage();
    }

    public void test_platinum() throws InterruptedException {
        Ps.Select_platinum_price();
        Ps.platinum_button_select();
        Ps.click_on_sendquote();
        Es.send_quote();
        Es.TC2_validate_message();
        Es.back_to_homePage();
    }

    public void test_ultimate() throws InterruptedException {
        Ps.SelectUltimate_price();
        Ps.ultimate_button_select();
        Ps.click_on_sendquote();
        Es.send_quote();
        Es.TC2_validate_message();
        Es.back_to_homePage();
    }

}
