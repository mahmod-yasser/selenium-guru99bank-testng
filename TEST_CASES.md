# Test cases — Guru99 Bank

| ID | Page | Scenario | Expected by the test |
|---|---|---|---|
| TC-GB-01..02 | Login | User ID or password left blank | "... must not be blank" |
| TC-GB-03 | Login | Type after a blank message | Message disappears |
| TC-GB-04 | Login | Unknown credentials | Alert "User or Password is not valid", empty form |
| TC-GB-05 | Login | Reset | Both fields empty |
| TC-GB-06..08 | Access request | Blank, invalid and valid email | Message for the first two only |
| TC-GB-09..22 | Manager menu | Open each of the 14 entries | Right page and heading |
| TC-GB-23 | Manager home | Open without a login | Page opens, manager ID empty (finding) |
| TC-GB-24..27 | New Customer | Name: blank, digits, special, leading space | Message for each |
| TC-GB-28 | New Customer | Date of birth blank | "Date Field must not be blank" |
| TC-GB-29..31 | New Customer | Address: blank, special, leading space | Message for each |
| TC-GB-32..35 | New Customer | City: blank, digits, special, leading space | Message for each |
| TC-GB-36..39 | New Customer | State: blank, digits, special, leading space | Message for each |
| TC-GB-40..44 | New Customer | PIN: blank, 2 digits, letters, special, leading space | Message for each |
| TC-GB-45..48 | New Customer | Mobile: blank, letters, special, leading space | Message for each |
| TC-GB-49..51 | New Customer | Email: blank, invalid, leading space | Message for each |
| TC-GB-52 | New Customer | Password blank | "Password must not be blank" |
| TC-GB-53 | New Customer | Valid data (not submitted) | No messages |
| TC-GB-54 | New Customer | Reset | All fields empty |
| TC-GB-55 | New Customer | Submit the empty form | Alert, stays on the page |
| TC-GB-56..70 | Edit/Delete Customer, New Account | Customer ID: blank, letters, special, leading space, valid | Message for the first four |
| TC-GB-71..98 | 7 account forms | Account number: blank, letters, special, leading space | Message for the first three (finding) |
| TC-GB-99..102 | Deposit | Amount: blank, letters, special; description blank | Message for each |
| TC-GB-103..106 | Withdrawal | Amount: blank, letters, special; description blank | Message for each |
| TC-GB-107..116 | Fund Transfer | Payer, payee, amount and description rules | Message for each |
| TC-GB-117..120 | New Account | Initial deposit: blank, letters, special, leading space | Message for each |
| TC-GB-121..124 | Customised Statement | Minimum value and transaction count: letters, special | Message for each |
| TC-GB-125..127 | Change Password | Each field blank | Message for each |
| TC-GB-128..131 | Edit Customer, New Account, Deposit, Fund Transfer | Submit the empty form | Alert, stays on the page |
