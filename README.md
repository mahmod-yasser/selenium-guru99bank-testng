# Selenium + Java + TestNG — Guru99 Bank

[![Tests](https://github.com/mahmod-yasser/selenium-guru99bank-testng/actions/workflows/tests.yml/badge.svg)](https://github.com/mahmod-yasser/selenium-guru99bank-testng/actions/workflows/tests.yml)

UI automation demo against the public practice site
[Guru99 Bank](https://demo.guru99.com/V4/).

## What it covers

**131 test executions** from 17 `@Test` methods, mostly data-driven. The full
list is in [TEST_CASES.md](TEST_CASES.md).

| Area | Executions | Coverage |
|---|---|---|
| Login and access request | 8 | Blank fields, unknown credentials, Reset, email rules |
| Manager menu | 15 | Every menu entry opens its page; access without a login |
| New Customer | 32 | Rules for each field, valid data, Reset, empty submit |
| Customer ID and account number | 43 | The same rules on all 10 forms that use them |
| Transactions and other forms | 33 | Amounts, fund transfer, statements, change password, empty submit |

## Findings

| Finding | Expected |
|---|---|
| Manager pages open without a login, with an empty manager ID | Redirect to the login page |
| Account number accepts a leading space on 7 forms, while customer ID rejects it | The same rule for both |

The tests assert these two behaviours, so they will fail if the site changes.

One more finding is not asserted: on the manager home page the footer covers
part of the side menu, so an entry such as Fund Transfer cannot be clicked there.

## Not covered

Creating customers and accounts, moving money and a successful login need a demo
account. Guru99 sends those credentials by email and they expire after 20 days.
The suite does not create an account and does not submit valid data.

## Design

- `pages/FormPage` finds fields by name and reads the message in the same table row.
- `pages/ManagerPage` lists every section with its menu text, file and heading.
- `base/BaseTest` starts one headless Chrome per class. Every test opens its own page.
- Explicit waits only. A screenshot is saved to `target/screenshots/` when a test fails.

## Run

Needs Java 17, Maven and Chrome.

```bash
mvn test
mvn test -Dheadless=false   # watch it run
```

GitHub Actions runs the suite on every pull request and on every push to `main`.

## Tech

Java 17 · Selenium WebDriver 4.55 · TestNG 7.10 · Maven · GitHub Actions

## About

Practice project by Mahmod Yasser Agamy, Software QA Engineer. Built on a public
demo site; not production work.
