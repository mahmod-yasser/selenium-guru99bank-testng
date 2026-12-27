package com.mahmodyasser.guru99bank.tests;

import com.mahmodyasser.guru99bank.base.BaseTest;
import com.mahmodyasser.guru99bank.pages.ManagerPage;
import com.mahmodyasser.guru99bank.pages.ManagerPage.Section;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/** TC-GB-99..131: amounts, transfers, statements and change password. Nothing is submitted with data. */
public class TransactionFormsTest extends BaseTest {

    private static final String LETTERS = "Characters are not allowed";
    private static final String SPECIAL = "Special characters are not allowed";
    private static final String NO_AMOUNT = "Amount field must not be blank";
    private static final String NO_DESCRIPTION = "Description can not be blank";

    @DataProvider(name = "rules")
    public Object[][] rules() {
        return new Object[][]{
                {"TC-GB-99", Section.DEPOSIT, "ammount", "", NO_AMOUNT},
                {"TC-GB-100", Section.DEPOSIT, "ammount", "12a", LETTERS},
                {"TC-GB-101", Section.DEPOSIT, "ammount", "1!", SPECIAL},
                {"TC-GB-102", Section.DEPOSIT, "desc", "", NO_DESCRIPTION},
                {"TC-GB-103", Section.WITHDRAWAL, "ammount", "", NO_AMOUNT},
                {"TC-GB-104", Section.WITHDRAWAL, "ammount", "12a", LETTERS},
                {"TC-GB-105", Section.WITHDRAWAL, "ammount", "1!", SPECIAL},
                {"TC-GB-106", Section.WITHDRAWAL, "desc", "", NO_DESCRIPTION},
                {"TC-GB-107", Section.FUND_TRANSFER, "payersaccount", "", "Payers Account Number must not be blank"},
                {"TC-GB-108", Section.FUND_TRANSFER, "payersaccount", "12a", LETTERS},
                {"TC-GB-109", Section.FUND_TRANSFER, "payersaccount", "1!", SPECIAL},
                {"TC-GB-110", Section.FUND_TRANSFER, "payeeaccount", "", "Payees Account Number must not be blank"},
                {"TC-GB-111", Section.FUND_TRANSFER, "payeeaccount", "12a", LETTERS},
                {"TC-GB-112", Section.FUND_TRANSFER, "payeeaccount", "1!", SPECIAL},
                {"TC-GB-113", Section.FUND_TRANSFER, "ammount", "", NO_AMOUNT},
                {"TC-GB-114", Section.FUND_TRANSFER, "ammount", "12a", LETTERS},
                {"TC-GB-115", Section.FUND_TRANSFER, "ammount", "1!", SPECIAL},
                {"TC-GB-116", Section.FUND_TRANSFER, "desc", "", NO_DESCRIPTION},
                {"TC-GB-117", Section.NEW_ACCOUNT, "inideposit", "", "Initial Deposit must not be blank"},
                {"TC-GB-118", Section.NEW_ACCOUNT, "inideposit", "12a", LETTERS},
                {"TC-GB-119", Section.NEW_ACCOUNT, "inideposit", "1!", SPECIAL},
                {"TC-GB-120", Section.NEW_ACCOUNT, "inideposit", " 1", "First character can not have space"},
                {"TC-GB-121", Section.CUSTOM_STATEMENT, "amountlowerlimit", "12a", LETTERS},
                {"TC-GB-122", Section.CUSTOM_STATEMENT, "amountlowerlimit", "1!", SPECIAL},
                {"TC-GB-123", Section.CUSTOM_STATEMENT, "numtransaction", "12a", LETTERS},
                {"TC-GB-124", Section.CUSTOM_STATEMENT, "numtransaction", "1!", SPECIAL},
                {"TC-GB-125", Section.CHANGE_PASSWORD, "oldpassword", "", "Old Password must not be blank"},
                {"TC-GB-126", Section.CHANGE_PASSWORD, "newpassword", "", "New Password must not be blank"},
                {"TC-GB-127", Section.CHANGE_PASSWORD, "confirmpassword", "", "Confirm Password must not be blank"},
        };
    }

    @Test(dataProvider = "rules", description = "TC-GB-99..127 Invalid input shows the field's message")
    public void fieldRules(String caseId, Section form, String field, String input, String expected) {
        ManagerPage page = new ManagerPage(driver).open(form);
        if (input.isEmpty()) {
            page.leaveEmpty(field);
        } else {
            page.type(field, input);
        }
        Assert.assertEquals(page.message(field, expected), expected, caseId + " " + field);
    }

    @DataProvider(name = "submitButtons")
    public Object[][] submitButtons() {
        return new Object[][]{
                {"TC-GB-128", Section.EDIT_CUSTOMER, "AccSubmit"},
                {"TC-GB-129", Section.NEW_ACCOUNT, "button2"},
                {"TC-GB-130", Section.DEPOSIT, "AccSubmit"},
                {"TC-GB-131", Section.FUND_TRANSFER, "AccSubmit"},
        };
    }

    @Test(dataProvider = "submitButtons",
            description = "TC-GB-128..131 Submitting an empty form is blocked with an alert")
    public void emptySubmit(String caseId, Section form, String button) {
        ManagerPage page = new ManagerPage(driver).open(form);
        page.click(button);
        String alert = page.acceptAlert();
        Assert.assertTrue(alert.toLowerCase().contains("please fill all fields"), caseId + " alert: " + alert);
        Assert.assertTrue(driver.getCurrentUrl().endsWith(form.file), driver.getCurrentUrl());
    }
}
