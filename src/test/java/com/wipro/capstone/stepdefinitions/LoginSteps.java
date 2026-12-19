package com.wipro.capstone.stepdefinitions;

import com.wipro.capstone.config.ConfigReader;
import com.wipro.capstone.context.TestContext;
import com.wipro.capstone.data.LoginData;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps {

    private final TestContext ctx;
    private String expectedWorkbookError;

    public LoginSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    @Given("the user is on the Swag Labs login page")
    public void theUserIsOnTheLoginPage() {
        Assert.assertTrue(ctx.loginPage().isLoginPageDisplayed(), "Login page is not displayed");
    }

    @When("the user logs in with valid credentials")
    public void theUserLogsInWithValidCredentials() {
        ctx.loginPage().login(ConfigReader.get("ui.username"), ConfigReader.get("ui.password"));
    }

    @When("the user logs in with username {string} and password {string}")
    public void theUserLogsInWith(String username, String password) {
        ctx.loginPage().login(username, password);
    }

    @When("the user logs in using spreadsheet case {string}")
    public void logInUsingWorkbook(String caseId) {
        String[] row = LoginData.find(caseId);
        expectedWorkbookError = row[2];
        ctx.loginPage().login(row[0], row[1]);
    }

    @Then("the login error should match the spreadsheet")
    public void verifySpreadsheetError() {
        Assert.assertNotNull(expectedWorkbookError, "No spreadsheet case loaded");
        Assert.assertEquals(ctx.loginPage().getErrorMessage(), expectedWorkbookError);
    }

    @Then("the products page should be displayed")
    public void theProductsPageShouldBeDisplayed() {
        Assert.assertTrue(ctx.inventoryPage().isDisplayed(), "Products page is not displayed");
        Assert.assertEquals(ctx.inventoryPage().getTitle(), "Products");
    }

    @Then("the error message {string} should be displayed")
    public void theErrorMessageShouldBeDisplayed(String expected) {
        Assert.assertEquals(ctx.loginPage().getErrorMessage(), expected);
    }

    @When("the user logs out")
    public void theUserLogsOut() {
        ctx.inventoryPage().logout();
    }

    @Then("the login page should be displayed")
    public void theLoginPageShouldBeDisplayed() {
        Assert.assertTrue(ctx.loginPage().isLoginPageDisplayed(), "User was not logged out");
    }
}
