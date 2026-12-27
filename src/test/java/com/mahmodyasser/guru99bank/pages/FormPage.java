package com.mahmodyasser.guru99bank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Shared behaviour of every Guru99 Bank form: fields are found by their name
 * attribute, and each table row shows its validation message in a label.
 */
public class FormPage {

    protected static final String BASE_URL = "https://demo.guru99.com/";

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public FormPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected WebElement field(String name) {
        return wait.until(ExpectedConditions.elementToBeClickable(By.name(name)));
    }

    /** Clears the field, types the value and leaves the field. */
    public void type(String name, String value) {
        WebElement input = field(name);
        input.clear();
        input.sendKeys(value);
        leave(input);
    }

    /** Enters an empty field and leaves it again. */
    public void leaveEmpty(String name) {
        WebElement input = field(name);
        input.click();
        leave(input);
    }

    /** Tabs out of the field. A date field needs several tabs: month, day, year, picker. */
    private void leave(WebElement input) {
        for (int i = 0; i < 5 && input.equals(driver.switchTo().activeElement()); i++) {
            new Actions(driver).sendKeys(Keys.TAB).perform();
        }
    }

    public String value(String name) {
        return field(name).getDomProperty("value");
    }

    private By messageOf(String name) {
        return By.xpath("//*[@name='" + name + "']/ancestor::tr[1]//label");
    }

    /** Waits for the expected message; returns the text that was really shown. */
    public String message(String name, String expected) {
        try {
            wait.until(ExpectedConditions.textToBe(messageOf(name), expected));
        } catch (TimeoutException e) {
            // Fall through, so the assertion reports the actual text.
        }
        return message(name);
    }

    /** Message shown right now, or an empty string when it is hidden. */
    public String message(String name) {
        return driver.findElement(messageOf(name)).getText().trim();
    }

    public void click(String buttonName) {
        field(buttonName).click();
    }

    /** Accepts the browser alert and returns its text. */
    public String acceptAlert() {
        var alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();
        alert.accept();
        return text;
    }
}
