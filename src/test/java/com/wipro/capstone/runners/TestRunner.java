package com.wipro.capstone.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Main runner (Cucumber + TestNG). Mobile and external booking lifecycle scenarios are excluded by default.
 * Override from the command line:  mvn test -Dcucumber.filter.tags="@smoke and not @mobile"
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.wipro.capstone.stepdefinitions", "com.wipro.capstone.hooks"},
        tags = "not @mobile and not @booking-live",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json",
                "rerun:target/failed_scenarios.txt",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

    // Set parallel = true to run scenarios in parallel (drivers are ThreadLocal, so it is safe)
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
