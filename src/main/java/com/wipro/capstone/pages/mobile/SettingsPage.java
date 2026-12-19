package com.wipro.capstone.pages.mobile;

import com.wipro.capstone.driver.MobileDriverManager;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/** Page object for the built-in Android Settings app (no APK needed for the demo). */
public class SettingsPage {

    // Works across most Android versions / vendors
    private final By connectivityEntry = By.xpath(
            "//*[contains(@text,'Network') or contains(@text,'Wi-Fi') or contains(@text,'Connections')]");

    private final AndroidDriver driver = MobileDriverManager.getDriver();
    private final WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    public String getCurrentPackage() {
        return driver.getCurrentPackage();
    }

    public boolean isConnectivityOptionVisible() {
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(connectivityEntry)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
