package com.wipro.capstone.stepdefinitions;

import com.wipro.capstone.context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ShoppingSteps {

    private final TestContext ctx;

    public ShoppingSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    @When("the user adds {string} to the cart")
    public void theUserAddsProductToTheCart(String product) {
        ctx.inventoryPage().addProductToCart(product);
    }

    @Then("the cart badge should show {string}")
    public void theCartBadgeShouldShow(String count) {
        Assert.assertEquals(ctx.inventoryPage().getCartCount(), count);
    }

    @When("the user opens the cart")
    public void theUserOpensTheCart() {
        ctx.inventoryPage().openCart();
    }

    @Then("the cart should contain {string}")
    public void theCartShouldContain(String product) {
        Assert.assertTrue(ctx.cartPage().getCartItemNames().contains(product),
                "Cart does not contain: " + product);
    }

    @When("the user sorts products by {string}")
    public void theUserSortsProductsBy(String option) {
        ctx.inventoryPage().sortBy(option);
    }

    @Then("the products should be sorted by price in ascending order")
    public void theProductsShouldBeSortedByPriceAscending() {
        List<Double> actual = ctx.inventoryPage().getAllPrices();
        Assert.assertTrue(actual.size() > 1, "Expected multiple product prices");
        List<Double> expected = new ArrayList<>(actual);
        Collections.sort(expected);
        Assert.assertEquals(actual, expected, "Prices are not in ascending order");
    }

    @Then("the products should be sorted by price in descending order")
    public void verifyPriceDescending() {
        List<Double> actual = ctx.inventoryPage().getAllPrices();
        Assert.assertTrue(actual.size() > 1, "Expected multiple product prices");
        List<Double> expected = new ArrayList<>(actual);
        expected.sort(Collections.reverseOrder());
        Assert.assertEquals(actual, expected, "Prices are not in descending order");
    }

    @When("the user removes {string} from the cart")
    public void removeProduct(String product) {
        ctx.cartPage().removeProduct(product);
    }

    @Then("the cart should be empty")
    public void verifyEmptyCart() {
        Assert.assertTrue(ctx.cartPage().getCartItemNames().isEmpty(), "Cart still contains products");
    }

    @When("the user proceeds to checkout")
    public void theUserProceedsToCheckout() {
        ctx.cartPage().clickCheckout();
    }

    @When("the user enters checkout details {string} {string} {string}")
    public void theUserEntersCheckoutDetails(String first, String last, String zip) {
        ctx.checkoutPage().enterDetails(first, last, zip);
    }

    @When("the user finishes the order")
    public void theUserFinishesTheOrder() {
        ctx.checkoutPage().finishOrder();
    }

    @Then("the order confirmation message {string} should be displayed")
    public void theOrderConfirmationShouldBeDisplayed(String message) {
        Assert.assertEquals(ctx.checkoutPage().getConfirmationMessage(), message);
    }
}
