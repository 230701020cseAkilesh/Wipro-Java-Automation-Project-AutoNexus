package com.wipro.capstone.context;

import com.wipro.capstone.api.PostsApi;
import com.wipro.capstone.pages.CartPage;
import com.wipro.capstone.pages.CheckoutPage;
import com.wipro.capstone.pages.InventoryPage;
import com.wipro.capstone.pages.LoginPage;
import com.wipro.capstone.pages.mobile.SettingsPage;
import io.restassured.response.Response;

/**
 * Shared state for one scenario. PicoContainer creates one instance per
 * scenario and injects it into every step-definition class.
 * Page objects are created lazily so they always use the current driver.
 */
public class TestContext {

    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    private SettingsPage settingsPage;
    private final PostsApi postsApi = new PostsApi();

    private Response response;

    public LoginPage loginPage() {
        if (loginPage == null) loginPage = new LoginPage();
        return loginPage;
    }

    public InventoryPage inventoryPage() {
        if (inventoryPage == null) inventoryPage = new InventoryPage();
        return inventoryPage;
    }

    public CartPage cartPage() {
        if (cartPage == null) cartPage = new CartPage();
        return cartPage;
    }

    public CheckoutPage checkoutPage() {
        if (checkoutPage == null) checkoutPage = new CheckoutPage();
        return checkoutPage;
    }

    public SettingsPage settingsPage() {
        if (settingsPage == null) settingsPage = new SettingsPage();
        return settingsPage;
    }

    public PostsApi postsApi() {
        return postsApi;
    }

    public Response getResponse() {
        return response;
    }

    public void setResponse(Response response) {
        this.response = response;
    }
}
