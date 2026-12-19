package com.wipro.capstone.stepdefinitions;

import com.wipro.capstone.config.ConfigReader;
import com.wipro.capstone.context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class MobileSteps {

    private final TestContext ctx;

    public MobileSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    @Given("the Android Settings app is launched")
    public void settingsAppIsLaunched() {
        Assert.assertEquals(ctx.settingsPage().getCurrentPackage(), ConfigReader.get("mobile.app.package"));
    }

    @Then("the Settings home screen should show connectivity options")
    public void settingsShowsConnectivityOptions() {
        Assert.assertTrue(ctx.settingsPage().isConnectivityOptionVisible(),
                "No Network / Wi-Fi / Connections entry found on the Settings screen");
    }
}
