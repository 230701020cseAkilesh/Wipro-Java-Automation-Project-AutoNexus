package com.wipro.capstone.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/** Re-runs only the scenarios that failed in the last run: mvn test -DsuiteXmlFile=testng-rerun.xml */
@CucumberOptions(
        features = "@target/failed_scenarios.txt",
        glue = {"com.wipro.capstone.stepdefinitions", "com.wipro.capstone.hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber-rerun.html"
        },
        monochrome = true
)
public class FailedScenariosRunner extends AbstractTestNGCucumberTests {
}
