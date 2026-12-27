package com.mahmodyasser.guru99bank.pages;

import org.openqa.selenium.WebDriver;

/** Bank login page, and the page that sends demo access details by email. */
public class LoginPage extends FormPage {

    public static final String USER_ID = "uid";
    public static final String PASSWORD = "password";
    public static final String EMAIL = "emailid";

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(BASE_URL + "V4/");
        field(USER_ID);
        return this;
    }

    public LoginPage openAccessRequest() {
        driver.get(BASE_URL);
        field(EMAIL);
        return this;
    }

    public void login(String userId, String password) {
        type(USER_ID, userId);
        type(PASSWORD, password);
        click("btnLogin");
    }
}
