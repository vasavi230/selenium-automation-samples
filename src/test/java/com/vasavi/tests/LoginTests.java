package com.vasavi.tests;

import com.vasavi.pages.InventoryPage;
import com.vasavi.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test
    public void validLogin() {
        LoginPage login = new LoginPage(driver);
        login.open("https://www.saucedemo.com/");
        login.login("standard_user", "secret_sauce");

        InventoryPage inv = new InventoryPage(driver);
        Assert.assertTrue(inv.isLoaded(), "Inventory page should load.");
    }

    @Test
    public void invalidLogin() {
        LoginPage login = new LoginPage(driver);
        login.open("https://www.saucedemo.com/");
        login.login("locked_out_user", "wrong_pass");

        Assert.assertTrue(login.getError().toLowerCase().contains("epic"),
                "Error message should appear for invalid login");
    }
}
