package com.xyz.core;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class DriverManager {

    private AndroidDriver driver;

    // To get device name, run "adb devices" in terminal to get device name
    private static final String DEVICE_NAME = "adb-129143748W004564-QACM0K._adb-tls-connect._tcp";
    private static final String PLATFORM_NAME = "Android";
    private static final String PLATFORM_VERSION = "14";
    private static final String APP_PACKAGE = "com.zhiliaoapp.musically";
    private static final String APP_ACTIVITY = "com.ss.android.ugc.aweme.main.MainActivity";
    private static final String SERVER_URL = "http://127.0.0.1:4723/";


    public AndroidDriver initializeDriver() {
        if (driver == null) {

            if (isBrowserStackExecution()) {
                // Browserstack implementation
            } else {
                driver = createLocalDriver();
            }
        }
        return driver;
    }

    private boolean isBrowserStackExecution() {
        return System.getenv("BROWSERSTACK_USERNAME") != null;
    }

    private AndroidDriver createLocalDriver() {
        try {
            UiAutomator2Options options = new UiAutomator2Options();
            options.setDeviceName(DEVICE_NAME);
            options.setPlatformName(PLATFORM_NAME);
            options.setPlatformVersion(PLATFORM_VERSION);
            options.setAutomationName("UIAutomator2");
//            options.setAppPackage(APP_PACKAGE);
//            options.setAppActivity(APP_ACTIVITY);
            options.setNoReset(true);

            driver = new AndroidDriver(new URL(SERVER_URL), options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
            System.out.println("Android Driver initialized successfully!");

        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Appium server URL: " + "SERVER_URL", e);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize AndroidDriver", e);
        }

        return driver;
    }

    public AndroidDriver getDriver() {
        return driver;
    }

    public void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        } else {
            System.out.println("Driver is not initialized.");
        }
    }

}
