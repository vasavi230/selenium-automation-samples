package com.vasavi.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage
{
    private WebDriver driver;
    private By inventory = By.id("inventory_container");

    public InventoryPage(WebDriver driver)
    {
    	this.driver = driver;
    }

    public boolean isLoaded() 
    {
        return driver.findElements(inventory).size() > 0;
    }
}
