package com.wipro.capstone.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public final class ScreenshotUtil {

    private ScreenshotUtil() {
    }

    public static byte[] asBytes(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    /** Saves a PNG into target/screenshots and returns its path. */
    public static Path saveToFile(WebDriver driver, String name) {
        try {
            Path dir = Paths.get("target", "screenshots");
            Files.createDirectories(dir);
            String safe = name.replaceAll("[^a-zA-Z0-9-_]", "_");
            String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            Path file = dir.resolve(safe + "_" + time + ".png");
            Files.write(file, asBytes(driver));
            return file;
        } catch (IOException e) {
            throw new IllegalStateException("Could not save screenshot", e);
        }
    }
}
