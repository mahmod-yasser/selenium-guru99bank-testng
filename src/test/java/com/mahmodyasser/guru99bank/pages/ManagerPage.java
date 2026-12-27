package com.mahmodyasser.guru99bank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Any page of the manager area: the side menu plus one form. */
public class ManagerPage extends FormPage {

    /** Side-menu entries with the file they open and the heading they show. */
    public enum Section {
        HOME("Manager", "Managerhomepage.php", "Welcome To Manager's Page of Guru99 Bank"),
        NEW_CUSTOMER("New Customer", "addcustomerpage.php", "Add New Customer"),
        EDIT_CUSTOMER("Edit Customer", "EditCustomer.php", "Edit Customer Form"),
        DELETE_CUSTOMER("Delete Customer", "DeleteCustomerInput.php", "Delete Customer Form"),
        NEW_ACCOUNT("New Account", "addAccount.php", "Add new account form"),
        EDIT_ACCOUNT("Edit Account", "editAccount.php", "Edit Account Form"),
        DELETE_ACCOUNT("Delete Account", "deleteAccountInput.php", "Delete Account Form"),
        DEPOSIT("Deposit", "DepositInput.php", "Amount Deposit Form"),
        WITHDRAWAL("Withdrawal", "WithdrawalInput.php", "Amount Withdrawal Form"),
        FUND_TRANSFER("Fund Transfer", "FundTransInput.php", "Fund transfer"),
        CHANGE_PASSWORD("Change Password", "PasswordInput.php", "Change Password"),
        BALANCE_ENQUIRY("Balance Enquiry", "BalEnqInput.php", "Balance Enquiry Form"),
        MINI_STATEMENT("Mini Statement", "MiniStatementInput.php", "Mini Statement Form"),
        CUSTOM_STATEMENT("Customised Statement", "CustomisedStatementInput.php", "Customized Statement Form");

        public final String menuText;
        public final String file;
        public final String heading;

        Section(String menuText, String file, String heading) {
            this.menuText = menuText;
            this.file = file;
            this.heading = heading;
        }
    }

    private static final By HEADING = By.className("heading3");

    public ManagerPage(WebDriver driver) {
        super(driver);
    }

    public ManagerPage open(Section section) {
        driver.get(BASE_URL + "V4/manager/" + section.file);
        wait.until(ExpectedConditions.presenceOfElementLocated(HEADING));
        return this;
    }

    /** Clicks a side-menu entry and waits for its page. */
    public void openFromMenu(Section section) {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector(".menusubnav a[href='" + section.file + "']"))).click();
        wait.until(ExpectedConditions.urlContains(section.file));
    }

    public String menuText(Section section) {
        return driver.findElement(
                By.cssSelector(".menusubnav a[href='" + section.file + "']")).getText().trim();
    }

    public String heading() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(HEADING)).getText().trim();
    }

    public String bodyText() {
        return driver.findElement(By.tagName("body")).getText();
    }
}
