package com.mahmodyasser.guru99bank.tests;

import com.mahmodyasser.guru99bank.base.BaseTest;
import com.mahmodyasser.guru99bank.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/** TC-GB-01..08: login form and the demo access request form. */
public class LoginTest extends BaseTest {

    @DataProvider(name = "blankFields")
    public Object[][] blankFields() {
        return new Object[][]{
                {"TC-GB-01", LoginPage.USER_ID, "User-ID must not be blank"},
                {"TC-GB-02", LoginPage.PASSWORD, "Password must not be blank"},
        };
    }

    @Test(dataProvider = "blankFields", description = "TC-GB-01..02 A blank login field shows its message")
    public void blankLoginField(String caseId, String field, String expected) {
        LoginPage page = new LoginPage(driver).open();
        page.leaveEmpty(field);
        Assert.assertEquals(page.message(field, expected), expected, caseId);
    }

    @Test(description = "TC-GB-03 Typing a user ID removes the blank message")
    public void messageDisappears() {
        LoginPage page = new LoginPage(driver).open();
        page.leaveEmpty(LoginPage.USER_ID);
        Assert.assertEquals(page.message(LoginPage.USER_ID, "User-ID must not be blank"),
                "User-ID must not be blank");
        page.type(LoginPage.USER_ID, "someone");
        Assert.assertEquals(page.message(LoginPage.USER_ID, ""), "");
    }

    @Test(description = "TC-GB-04 Unknown credentials are rejected with an alert")
    public void unknownCredentials() {
        LoginPage page = new LoginPage(driver).open();
        page.login("nosuchuser", "nosuchvalue");
        Assert.assertEquals(page.acceptAlert(), "User or Password is not valid");
        Assert.assertEquals(page.value(LoginPage.USER_ID), "", "An empty login form should be shown again");
        Assert.assertFalse(driver.getCurrentUrl().contains("/manager/"), driver.getCurrentUrl());
    }

    @Test(description = "TC-GB-05 Reset clears both login fields")
    public void resetLogin() {
        LoginPage page = new LoginPage(driver).open();
        page.type(LoginPage.USER_ID, "someone");
        page.type(LoginPage.PASSWORD, "something");
        page.click("btnReset");
        Assert.assertEquals(page.value(LoginPage.USER_ID), "");
        Assert.assertEquals(page.value(LoginPage.PASSWORD), "");
    }

    // The access form is never submitted, so no demo account is created.
    @Test(description = "TC-GB-06 Access request: blank email")
    public void accessBlankEmail() {
        LoginPage page = new LoginPage(driver).openAccessRequest();
        page.leaveEmpty(LoginPage.EMAIL);
        Assert.assertEquals(page.message(LoginPage.EMAIL, "Email ID must not be blank"),
                "Email ID must not be blank");
    }

    @Test(description = "TC-GB-07 Access request: invalid email")
    public void accessInvalidEmail() {
        LoginPage page = new LoginPage(driver).openAccessRequest();
        page.type(LoginPage.EMAIL, "abc");
        Assert.assertEquals(page.message(LoginPage.EMAIL, "Email ID is not valid"), "Email ID is not valid");
    }

    @Test(description = "TC-GB-08 Access request: a valid email shows no message")
    public void accessValidEmail() {
        LoginPage page = new LoginPage(driver).openAccessRequest();
        page.type(LoginPage.EMAIL, "tester@example.com");
        Assert.assertEquals(page.message(LoginPage.EMAIL, ""), "");
    }
}
