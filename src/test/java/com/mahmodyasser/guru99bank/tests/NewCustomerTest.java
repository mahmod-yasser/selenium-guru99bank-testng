package com.mahmodyasser.guru99bank.tests;

import com.mahmodyasser.guru99bank.base.BaseTest;
import com.mahmodyasser.guru99bank.pages.ManagerPage;
import com.mahmodyasser.guru99bank.pages.ManagerPage.Section;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.LinkedHashMap;
import java.util.Map;

/** TC-GB-24..55: New Customer form. Valid data is never submitted. */
public class NewCustomerTest extends BaseTest {

    private static final String DIGITS = "Numbers are not allowed";
    private static final String LETTERS = "Characters are not allowed";
    private static final String SPECIAL = "Special characters are not allowed";
    private static final String SPACE = "First character can not have space";

    @DataProvider(name = "invalid")
    public Object[][] invalid() {
        return new Object[][]{
                {"TC-GB-24", "name", "", "Customer name must not be blank"},
                {"TC-GB-25", "name", "abc12", DIGITS},
                {"TC-GB-26", "name", "abc!", SPECIAL},
                {"TC-GB-27", "name", " abc", SPACE},
                {"TC-GB-28", "dob", "", "Date Field must not be blank"},
                {"TC-GB-29", "addr", "", "Address Field must not be blank"},
                {"TC-GB-30", "addr", "abc!", SPECIAL},
                {"TC-GB-31", "addr", " abc", SPACE},
                {"TC-GB-32", "city", "", "City Field must not be blank"},
                {"TC-GB-33", "city", "abc12", DIGITS},
                {"TC-GB-34", "city", "abc!", SPECIAL},
                {"TC-GB-35", "city", " abc", SPACE},
                {"TC-GB-36", "state", "", "State must not be blank"},
                {"TC-GB-37", "state", "abc12", DIGITS},
                {"TC-GB-38", "state", "abc!", SPECIAL},
                {"TC-GB-39", "state", " abc", SPACE},
                {"TC-GB-40", "pinno", "", "PIN Code must not be blank"},
                {"TC-GB-41", "pinno", "12", "PIN Code must have 6 Digits"},
                {"TC-GB-42", "pinno", "12a", LETTERS},
                {"TC-GB-43", "pinno", "!", SPECIAL},
                {"TC-GB-44", "pinno", " 1", SPACE},
                {"TC-GB-45", "telephoneno", "", "Mobile no must not be blank"},
                {"TC-GB-46", "telephoneno", "12a", LETTERS},
                {"TC-GB-47", "telephoneno", "!@", SPECIAL},
                {"TC-GB-48", "telephoneno", " 12", SPACE},
                {"TC-GB-49", "emailid", "", "Email-ID must not be blank"},
                {"TC-GB-50", "emailid", "abc@", "Email-ID is not valid"},
                {"TC-GB-51", "emailid", " a@b.co", SPACE},
                {"TC-GB-52", "password", "", "Password must not be blank"},
        };
    }

    @Test(dataProvider = "invalid", description = "TC-GB-24..52 Invalid input shows the field's message")
    public void invalidInput(String caseId, String field, String input, String expected) {
        ManagerPage page = new ManagerPage(driver).open(Section.NEW_CUSTOMER);
        if (input.isEmpty()) {
            page.leaveEmpty(field);
        } else {
            page.type(field, input);
        }
        Assert.assertEquals(page.message(field, expected), expected, caseId + " " + field);
    }

    private static Map<String, String> validData() {
        Map<String, String> data = new LinkedHashMap<>();
        data.put("name", "Test Customer");
        data.put("addr", "12 Test Street");
        data.put("city", "Giza");
        data.put("state", "Giza");
        data.put("pinno", "123456");
        data.put("telephoneno", "01000000000");
        data.put("emailid", "tester@example.com");
        return data;
    }

    @Test(description = "TC-GB-53 Valid data shows no messages")
    public void validInput() {
        ManagerPage page = new ManagerPage(driver).open(Section.NEW_CUSTOMER);
        validData().forEach((field, value) -> {
            page.type(field, value);
            Assert.assertEquals(page.message(field, ""), "", field);
        });
    }

    @Test(description = "TC-GB-54 Reset clears the form")
    public void resetForm() {
        ManagerPage page = new ManagerPage(driver).open(Section.NEW_CUSTOMER);
        validData().forEach(page::type);
        page.click("res");
        validData().keySet().forEach(field -> Assert.assertEquals(page.value(field), "", field));
    }

    @Test(description = "TC-GB-55 Submitting an empty form is blocked with an alert")
    public void emptySubmit() {
        ManagerPage page = new ManagerPage(driver).open(Section.NEW_CUSTOMER);
        page.click("sub");
        Assert.assertTrue(page.acceptAlert().toLowerCase().contains("please fill all fields"));
        Assert.assertTrue(driver.getCurrentUrl().endsWith(Section.NEW_CUSTOMER.file), driver.getCurrentUrl());
    }
}
