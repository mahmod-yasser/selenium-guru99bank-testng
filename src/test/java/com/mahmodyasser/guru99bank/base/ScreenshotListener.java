package com.mahmodyasser.guru99bank.base;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Saves a screenshot to target/screenshots/ whenever a test fails. */
public class ScreenshotListener implements ITestListener {

    private static final Path DIRECTORY = Path.of("target", "screenshots");

    @Override
    public void onTestFailure(ITestResult result) {
        if (!(result.getInstance() instanceof BaseTest test)
                || !(test.driver() instanceof TakesScreenshot camera)) {
            return;
        }
        String name = result.getMethod().getMethodName() + "-" + System.currentTimeMillis() + ".png";
        try {
            Files.createDirectories(DIRECTORY);
            Files.write(DIRECTORY.resolve(name), camera.getScreenshotAs(OutputType.BYTES));
        } catch (IOException | RuntimeException e) {
            // Logged only: a screenshot problem must not hide the real failure.
            System.err.println("Could not save screenshot " + name + ": " + e);
        }
    }
}
