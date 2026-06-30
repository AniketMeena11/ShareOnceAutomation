# Share Once - Selenium TestNG Automation Framework

## Tech Stack
| Tool | Version |
|------|---------|
| Language | Java 11+ |
| Automation | Selenium 4.18 |
| Test Framework | TestNG 7.9 |
| Build Tool | Maven |
| Driver Manager | WebDriverManager (auto) |
| Reports | Extent Reports 5 |

---

## Project Structure

```
ShareOnceAutomation/
├── pom.xml                          ← Maven dependencies
├── src/
│   ├── main/java/com/shareonce/
│   │   ├── base/
│   │   │   └── BaseTest.java        ← Driver setup/teardown
│   │   ├── pages/
│   │   │   ├── ShareOncePage.java   ← Page Object - Main form
│   │   │   └── ViewSecretPage.java  ← Page Object - View screen
│   │   └── utils/
│   │       ├── ConfigReader.java    ← Reads config.properties
│   │       ├── ExtentReportManager.java ← HTML Reports
│   │       └── ScreenshotUtil.java  ← Screenshots on failure
│   └── test/
│       ├── java/com/shareonce/tests/
│       │   └── ShareOnceTests.java  ← All 34 Test Cases
│       └── resources/
│           ├── config.properties    ← URL, browser, wait times
│           └── testng.xml           ← TestNG suite config
└── test-output/                     ← Reports + Screenshots (auto-created)
```

---

## Setup Steps in Eclipse

### Step 1 — Install Maven in Eclipse
1. Open Eclipse
2. Go to **Help → Eclipse Marketplace**
3. Search for **"Maven"**
4. Install **"Maven Integration for Eclipse (m2e)"**
5. Restart Eclipse

### Step 2 — Import the Project
1. **File → Import → Maven → Existing Maven Projects**
2. Browse to the `ShareOnceAutomation` folder
3. Click **Finish**
4. Wait for Maven to download all dependencies (first time takes 2–5 minutes)

### Step 3 — Verify Java Version
1. Right-click project → **Properties → Java Build Path**
2. Make sure Java 11 or higher is selected

### Step 4 — Update config.properties (if needed)
File: `src/test/resources/config.properties`
```
base.url=https://messagespectrum.com/Secret.aspx
browser=chrome
headless=false
```

### Step 5 — Run the Tests

**Option A — Run via testng.xml**
1. Right-click `src/test/resources/testng.xml`
2. Select **Run As → TestNG Suite**

**Option B — Run via Maven**
1. Right-click project → **Run As → Maven Test**

**Option C — Run single test**
1. Open `ShareOnceTests.java`
2. Right-click any method → **Run As → TestNG Test**

---

## After Running Tests

- **HTML Report:** `test-output/ExtentReport.html` — open in browser
- **Screenshots:** `test-output/screenshots/` — only saved on test failure
- **TestNG Results:** `test-output/index.html`

---

## Important Notes

### Locator Update (Required Before First Run)
The element IDs in `ShareOncePage.java` (e.g. `txtPassword`, `btnGeneratePassword`)
are assumed IDs. You MUST inspect the actual elements on the live site and update
them to match real IDs.

**How to inspect:**
1. Open `https://messagespectrum.com/Secret.aspx` in Chrome
2. Right-click any element → **Inspect**
3. Note the `id`, `name`, or `class` attribute
4. Update the corresponding `@FindBy` in `ShareOncePage.java`

### Captcha Note
If the site uses Google reCAPTCHA (image-based), it cannot be automated.
For those test cases (TC_023, TC_024), the checkbox captcha is assumed.
If it is reCAPTCHA, those tests must be run manually or with a bypass key.

---

## 34 Test Cases Covered

| Module | TC IDs |
|--------|--------|
| Generate Password | TC_001 – TC_004 |
| Body Area | TC_005 – TC_008 |
| Expires In | TC_009 – TC_013 |
| Allow Multiple Views | TC_014 – TC_018 |
| Generate Link with Password | TC_019 – TC_022 |
| Captcha | TC_023 – TC_024 |
| Attach Files | TC_025 – TC_028 |
| Create Secret Link | TC_029 – TC_034 |
