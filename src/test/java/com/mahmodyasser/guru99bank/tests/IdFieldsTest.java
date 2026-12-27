package com.mahmodyasser.guru99bank.tests;

import com.mahmodyasser.guru99bank.base.BaseTest;
import com.mahmodyasser.guru99bank.pages.ManagerPage;
import com.mahmodyasser.guru99bank.pages.ManagerPage.Section;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

/** TC-GB-56..98: customer ID and account number rules on every form that has them. */
public class IdFieldsTest extends BaseTest {

    private static final List<Section> CUSTOMER_ID_FORMS = List.of(
            Section.EDIT_CUSTOMER, Section.DELETE_CUSTOMER, Section.NEW_ACCOUNT);
    private static final List<Section> ACCOUNT_NUMBER_FORMS = List.of(
            Section.EDIT_ACCOUNT, Section.DELETE_ACCOUNT, Section.DEPOSIT, Section.WITHDRAWAL,
            Section.BALANCE_ENQUIRY, Section.MINI_STATEMENT, Section.CUSTOM_STATEMENT);

    private static final String[][] CUSTOMER_ID_RULES = {
            {"", "Customer ID is required"},
            {"12a", "Characters are not allowed"},
            {"1!", "Special characters are not allowed"},
            {" 1", "First character can not have space"},
            {"123", ""},
    };
    // Finding: unlike the customer ID, a leading space is accepted here.
    private static final String[][] ACCOUNT_NUMBER_RULES = {
            {"", "Account Number must not be blank"},
            {"12a", "Characters are not allowed"},
            {"1!", "Special characters are not allowed"},
            {" 1", ""},
    };

    private static Object[][] combine(List<Section> forms, String[][] rules) {
        List<Object[]> rows = new ArrayList<>();
        for (Section form : forms) {
            for (String[] rule : rules) {
                rows.add(new Object[]{form, rule[0], rule[1]});
            }
        }
        return rows.toArray(Object[][]::new);
    }

    @DataProvider(name = "customerId")
    public Object[][] customerId() {
        return combine(CUSTOMER_ID_FORMS, CUSTOMER_ID_RULES);
    }

    @DataProvider(name = "accountNumber")
    public Object[][] accountNumber() {
        return combine(ACCOUNT_NUMBER_FORMS, ACCOUNT_NUMBER_RULES);
    }

    @Test(dataProvider = "customerId", description = "TC-GB-56..70 Customer ID rules")
    public void customerIdRules(Section form, String input, String expected) {
        check(form, "cusid", input, expected);
    }

    @Test(dataProvider = "accountNumber", description = "TC-GB-71..98 Account number rules")
    public void accountNumberRules(Section form, String input, String expected) {
        check(form, "accountno", input, expected);
    }

    private void check(Section form, String field, String input, String expected) {
        ManagerPage page = new ManagerPage(driver).open(form);
        if (input.isEmpty()) {
            page.leaveEmpty(field);
        } else {
            page.type(field, input);
        }
        Assert.assertEquals(page.message(field, expected), expected, form + " input '" + input + "'");
    }
}
