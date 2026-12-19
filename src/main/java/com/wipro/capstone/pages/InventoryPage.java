package com.wipro.capstone.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class InventoryPage extends BasePage {

    private final By pageTitle = By.className("title");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartLink = By.className("shopping_cart_link");
    private final By sortDropdown = By.cssSelector("[data-test='product-sort-container']");
    private final By itemPrices = By.className("inventory_item_price");
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");

    public boolean isDisplayed() {
        return isDisplayed(pageTitle);
    }

    public String getTitle() {
        return getText(pageTitle);
    }

    public void addProductToCart(String productName) {
        By addButton = By.xpath("//div[contains(@class,'inventory_item_name') and text()='" + productName
                + "']/ancestor::div[@class='inventory_item']//button");
        click(addButton);
    }

    public String getCartCount() {
        return getText(cartBadge);
    }

    public void openCart() {
        click(cartLink);
    }

    public void sortBy(String visibleText) {
        new Select(waitForVisible(sortDropdown)).selectByVisibleText(visibleText);
    }

    public List<Double> getAllPrices() {
        waitForVisible(itemPrices);
        List<Double> prices = new ArrayList<>();
        for (WebElement element : findAll(itemPrices)) {
            prices.add(Double.parseDouble(element.getText().replace("$", "").trim()));
        }
        return prices;
    }

    public void logout() {
        click(menuButton);
        click(logoutLink);
    }
}
