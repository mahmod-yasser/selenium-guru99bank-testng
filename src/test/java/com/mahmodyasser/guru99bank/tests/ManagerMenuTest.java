package com.mahmodyasser.guru99bank.tests;

import com.mahmodyasser.guru99bank.base.BaseTest;
import com.mahmodyasser.guru99bank.pages.ManagerPage;
import com.mahmodyasser.guru99bank.pages.ManagerPage.Section;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Arrays;

/** TC-GB-09..23: side menu of the manager area. */
public class ManagerMenuTest extends BaseTest {

    @DataProvider(name = "sections")
    public Object[][] sections() {
        return Arrays.stream(Section.values()).map(s -> new Object[]{s}).toArray(Object[][]::new);
    }

    @Test(dataProvider = "sections", description = "TC-GB-09..22 Each menu entry opens its page")
    public void menuOpensPage(Section section) {
        // Start on another page, so the entry really has to navigate.
        Section start = section == Section.HOME ? Section.NEW_CUSTOMER : Section.HOME;
        ManagerPage page = new ManagerPage(driver).open(start);
        Assert.assertEquals(page.menuText(section), section.menuText);
        page.openFromMenu(section);
        Assert.assertEquals(page.heading().toLowerCase(), section.heading.toLowerCase());
    }

    // Characterises a known gap of the demo: this page should require a login.
    @Test(description = "TC-GB-23 Finding: the manager area opens without a login")
    public void managerAreaOpensWithoutLogin() {
        driver.manage().deleteAllCookies();
        ManagerPage page = new ManagerPage(driver).open(Section.HOME);
        Assert.assertTrue(driver.getCurrentUrl().endsWith(Section.HOME.file), driver.getCurrentUrl());
        Assert.assertTrue(page.bodyText().lines().anyMatch(line -> line.trim().equals("Manger Id :")),
                "The manager ID (spelled 'Manger Id' on the site) should be empty without a login");
    }
}
