package com.juaracoding.ecommerce;

import java.net.MalformedURLException;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.juaracoding.ecommerce.screens.InventoryScreen;
import com.juaracoding.ecommerce.screens.LoginScreen;
import com.juaracoding.ecommerce.services.DriverService;

import io.appium.java_client.android.AndroidDriver;

public class CatalogTest {
     @Test
  public void addToCartTest() throws MalformedURLException {
    AndroidDriver driver = DriverService.buildDriver();

    LoginScreen loginScreen = new LoginScreen(driver);
    loginScreen.login();

    InventoryScreen inventoryScreen = new InventoryScreen(driver);
    int productIndex = 0;
    Assert.assertEquals(inventoryScreen.getProductNameBy(productIndex), "Sauce Labs Backpack");

    inventoryScreen.addToCartBy(productIndex);
    Assert.assertEquals(inventoryScreen.getButtonRemoveCartBy(productIndex), "REMOVE");
    Assert.assertEquals(inventoryScreen.getTotalCart(), "1");
    driver.quit();
  }
}
