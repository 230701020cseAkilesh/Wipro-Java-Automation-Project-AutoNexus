package com.wipro.capstone.hooks;

import com.wipro.capstone.config.ConfigReader;
import com.wipro.capstone.driver.DriverFactory;
import com.wipro.capstone.driver.DriverManager;
import com.wipro.capstone.driver.MobileDriverFactory;
import com.wipro.capstone.driver.MobileDriverManager;
import com.wipro.capstone.utils.ScreenshotUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

/**
 * Setup / teardown + failure handling.
 * On failure a screenshot is attached to the Extent + Cucumber reports and saved to target/screenshots.
 */
public class Hooks {

    private static final Logger LOG = LogManager.getLogger(Hooks.class);

    @Before(order = 0)
    public void logScenarioStart(Scenario scenario) {
        LOG.info("=== START: {} {} ===", scenario.getName(), scenario.getSourceTagNames());
    }

    @Before(value = "@ui", order = 1)
    public void startBrowser() {
        DriverManager.setDriver(DriverFactory.createDriver());
        DriverManager.getDriver().get(ConfigReader.get("ui.base.url"));
    }

    @After(value = "@ui", order = 1)
    public void stopBrowser(Scenario scenario) {
        try {
            if (scenario.isFailed() && DriverManager.hasDriver()) {
                captureFailure(DriverManager.getDriver(), scenario);
            }
        } finally {
            DriverManager.unload();
        }
    }

    @Before(value = "@mobile", order = 1)
    public void startMobileSession() {
        MobileDriverManager.setDriver(MobileDriverFactory.createDriver());
    }

    @After(value = "@mobile", order = 1)
    public void stopMobileSession(Scenario scenario) {
        try {
            if (scenario.isFailed() && MobileDriverManager.hasDriver()) {
                captureFailure(MobileDriverManager.getDriver(), scenario);
            }
        } finally {
            MobileDriverManager.unload();
        }
    }

    @After(order = 0)
    public void logScenarioEnd(Scenario scenario) {
        LOG.info("=== END: {} -> {} ===", scenario.getName(), scenario.getStatus());
    }

    private void captureFailure(WebDriver driver, Scenario scenario) {
        try {
            byte[] png = ScreenshotUtil.asBytes(driver);
            scenario.attach(png, "image/png", "Failure screenshot - " + scenario.getName());
            ScreenshotUtil.saveToFile(driver, scenario.getName());
        } catch (Exception e) {
            LOG.warn("Could not capture screenshot: {}", e.getMessage());
        }
    }
}
