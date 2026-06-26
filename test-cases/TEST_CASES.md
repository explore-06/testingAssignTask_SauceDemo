# Test Cases — SauceDemo Automation

**App:** https://www.saucedemo.com/
**Tech Used:** Java + Selenium WebDriver + TestNG
**Browser:** Chrome

---

## Login Tests

| ID | What I'm Testing | Steps | Expected Output | Priority | Type |
|----|-----------------|-------|-----------------|----------|------|
| TC_LOGIN_001 | Normal login works | 1. Go to site 2. Enter standard_user / secret_sauce 3. Click Login | Should land on inventory page, Products heading visible | High | Positive |
| TC_LOGIN_002 | Wrong password should fail | 1. Enter wrong username/password 2. Click Login | Error message appears, stays on login page | High | Negative |
| TC_LOGIN_003 | Locked account | 1. Enter locked_out_user / secret_sauce 2. Click Login | Shows locked out error message | High | Negative |
| TC_LOGIN_004 | Both fields empty | 1. Don't enter anything 2. Click Login | Says username is required | Medium | Edge Case |
| TC_LOGIN_005 | Only password empty | 1. Enter username only 2. Click Login | Says password is required | Medium | Edge Case |
| TC_LOGIN_006 | Only username empty | 1. Enter password only 2. Click Login | Says username is required | Medium | Edge Case |
| TC_LOGIN_007 | SQL injection attempt | 1. Enter ' OR '1'='1 in both fields 2. Click Login | Login should be rejected | High | Security |
| TC_LOGIN_008 | Very long text input | 1. Paste 100+ characters in both fields 2. Click Login | Should reject, no crash | Medium | Edge Case |
| TC_LOGIN_009 | Special characters | 1. Enter user@#$%^&*() as username 2. Click Login | Should reject with error | Medium | Edge Case |

---

## Dashboard Tests

| ID | What I'm Testing | Steps | Expected Output | Priority | Type |
|----|-----------------|-------|-----------------|----------|------|
| TC_DASH_001 | Page title check | 1. Login 2. Check tab title | Title shows "Swag Labs" | High | Positive |
| TC_DASH_002 | URL check after login | 1. Login 2. Check URL bar | URL has inventory.html in it | High | Positive |
| TC_DASH_003 | Main UI elements visible | 1. Login 2. Look for logo, menu, cart, heading, products | All 5 should be on screen | High | Positive |
| TC_DASH_004 | Products actually load | 1. Login 2. Count items on page | At least 1 product visible | Medium | Positive |

---

## Cart Tests

| ID | What I'm Testing | Steps | Expected Output | Priority | Type |
|----|-----------------|-------|-----------------|----------|------|
| TC_CART_001 | Add item, check badge | 1. Login 2. Click Add to cart on first item 3. Check cart icon | Badge shows 1 | High | E2E |
| TC_CART_002 | Check item shows in cart | 1. Login 2. Add Sauce Labs Backpack 3. Open cart | Cart title = Your Cart, correct item listed | High | E2E |
| TC_CART_003 | Cart page buttons | 1. Login 2. Add item 3. Go to cart 4. Check buttons | Checkout and Continue Shopping both visible | Medium | E2E |

---

## Logout Tests

| ID | What I'm Testing | Steps | Expected Output | Priority | Type |
|----|-----------------|-------|-----------------|----------|------|
| TC_LOGOUT_001 | Logout takes you back to login | 1. Login 2. Open menu 3. Click Logout | Redirected to login page | High | Positive |
| TC_LOGOUT_002 | Can't access dashboard after logout | 1. Login 2. Logout 3. Try going to inventory.html directly | Redirected to login, can't see inventory | High | Security |

---

## Notes

- Ran everything on Chrome, Windows 11
- standard_user / secret_sauce used for all valid login tests
- ChromeDriver managed automatically so no manual setup needed
- Tests run one at a time, not parallel
- If any test fails a screenshot gets saved automatically
