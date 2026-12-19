package com.wipro.capstone.driver;

import com.wipro.capstone.config.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/** Creates an Android session on a running Appium 2 server. */
public final class MobileDriverFactory {

    private MobileDriverFactory() {
    }

    public static AndroidDriver createDriver() {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(ConfigReader.get("mobile.platform"))
                .setDeviceName(ConfigReader.get("mobile.device.name"))
                .setAutomationName(ConfigReader.get("mobile.automation.name"))
                .setAppPackage(ConfigReader.get("mobile.app.package"))
                .setAppActivity(ConfigReader.get("mobile.app.activity"))
                .setNoReset(true)
                .setNewCommandTimeout(Duration.ofSeconds(120));
        try {
            return new AndroidDriver(new URL(ConfigReader.get("appium.server.url")), options);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid appium.server.url", e);
        }
    }
}
