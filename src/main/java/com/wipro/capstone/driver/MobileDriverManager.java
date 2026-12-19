package com.wipro.capstone.driver;

import io.appium.java_client.android.AndroidDriver;

/** Holds one Appium session per thread. */
public final class MobileDriverManager {

    private static final ThreadLocal<AndroidDriver> DRIVER = new ThreadLocal<>();

    private MobileDriverManager() {
    }

    public static AndroidDriver getDriver() {
        AndroidDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException(
                    "No Appium session. Does the scenario/feature have the @mobile tag?");
        }
        return driver;
    }

    public static boolean hasDriver() {
        return DRIVER.get() != null;
    }

    public static void setDriver(AndroidDriver driver) {
        DRIVER.set(driver);
    }

    public static void unload() {
        AndroidDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}
