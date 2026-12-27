package com.mahmodyasser.guru99bank.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

/**
 * One headless Chrome per test class; every test opens its own page first.
 * Run headed with -Dheadless=false. CHROME_BIN selects the browser binary.
 */
public abstract class BaseTest {

    /** Google ad hosts: full-page ads can intercept clicks. */
    private static final String BLOCKED_AD_HOSTS = String.join(",",
            "MAP *.googlesyndication.com 127.0.0.1",
            "MAP *.doubleclick.net 127.0.0.1",
            "MAP www.googletagservices.com 127.0.0.1");

    protected WebDriver driver;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        if (!"false".equalsIgnoreCase(System.getProperty("headless", "true"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage",
                "--window-size=1920,1080", "--disable-notifications",
                "--host-resolver-rules=" + BLOCKED_AD_HOSTS);
        String bin = System.getenv("CHROME_BIN");
        if (bin != null && !bin.isBlank()) {
            options.setBinary(bin);
        }
        driver = new ChromeDriver(options);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Current driver, for the screenshot-on-failure listener. */
    public WebDriver driver() {
        return driver;
    }
}
