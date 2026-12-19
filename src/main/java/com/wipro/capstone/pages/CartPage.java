package com.wipro.capstone.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {

    private final By cartItemNames = By.cssSelector(".cart_item .inventory_item_name");
    private final By checkoutButton = By.id("checkout");

    public List<String> getCartItemNames() {
        waitForVisible(checkoutButton);
        List<String> names = new ArrayList<>();
        for (WebElement element : findAll(cartItemNames)) {
            names.add(element.getText().trim());
        }
        return names;
    }

    public void clickCheckout() {
        click(checkoutButton);
    }
}
