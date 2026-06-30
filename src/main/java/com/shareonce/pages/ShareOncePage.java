package com.shareonce.pages;

import com.shareonce.utils.ConfigReader;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * ShareOncePage - Page Object Model for messagespectrum.com/Secret.aspx
 * Contains all locators and reusable actions for the Share Once form.
 */
public class ShareOncePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ── Constructor ──────────────────────────────────────────────────────────

    public ShareOncePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(ConfigReader.getInt("explicit.wait")));
        PageFactory.initElements(driver, this);
    }

    // ── Locators ─────────────────────────────────────────────────────────────

    @FindBy(id = "ctl00_ContentPlaceHolder1_txtLinkPassword")
    private WebElement passwordField;

    @FindBy(id = "ctl00_ContentPlaceHolder1_btnGenerateRandomPassword")
    private WebElement generatePasswordButton;

    @FindBy(id = "ctl00_ContentPlaceHolder1_txtSecretText")
    private WebElement bodyTextArea;

    @FindBy(id = "ctl00_ContentPlaceHolder1_ddlExpiryDays")
    private WebElement expiryDropdown;

    @FindBy(id = "ctl00_ContentPlaceHolder1_txtExpiryDays")
    private WebElement customExpiryInput;

    @FindBy(id = "ctl00_ContentPlaceHolder1_chkAllowMultipleView")
    private WebElement allowMultipleViewsCheckbox;

    @FindBy(id = "ctl00_ContentPlaceHolder1_chkCreatePassword")
    private WebElement generateLinkWithPasswordCheckbox;

    @FindBy(xpath = "//div[@class = \"recaptcha-checkbox-border\"]")
    private WebElement captchaCheckbox;

    @FindBy(id = "ctl00_ContentPlaceHolder1_btnGenerateSecretLink")
    private WebElement createSecretLinkButton;

    @FindBy(id = "lblSecretLink")
    private WebElement generatedSecretLink;

    @FindBy(id = "ctl00_ContentPlaceHolder1_BtnAttachment")
    private WebElement attachFilesButton;

    @FindBy(xpath = "//input[@name  = 'ctl03']")
    private WebElement fileUploadInput;

    @FindBy(id = "lblValidationMessage")
    private WebElement validationMessage;

    @FindBy(id = "ctl00_ContentPlaceHolder1_lblSecretKeyWarningMsg")
    private WebElement multipleViewsMessage;

    @FindBy(id = "ctl00_ContentPlaceHolder1_btnCreateSecretLink")
    private WebElement createNewSecretLinkButton;

    // ── Actions ──────────────────────────────────────────────────────────────

    /**
     * Clicks the Generate Password button
     */
    public void clickGeneratePassword() {
        wait.until(ExpectedConditions.elementToBeClickable(generatePasswordButton)).click();
    }

    /**
     * Returns the current value of the password field
     */
    public String getPasswordFieldValue() {
        wait.until(ExpectedConditions.visibilityOf(passwordField));
        return passwordField.getAttribute("value");
    }

    /**
     * Enters text into the Body/Secret content area
     */
    public void enterSecretBody(String text) {
        wait.until(ExpectedConditions.visibilityOf(bodyTextArea));
        bodyTextArea.clear();
        bodyTextArea.sendKeys(text);
    }

    /**
     * Returns the current value of the Body text area
     */
    public String getBodyValue() {
        return bodyTextArea.getAttribute("value");
    }

    /**
     * Clears the body text area
     */
    public void clearBody() {
        bodyTextArea.clear();
    }

    /**
     * Selects an option from the Expires In dropdown by visible text
     */
    public void selectExpiry(String visibleText) {
        wait.until(ExpectedConditions.visibilityOf(expiryDropdown));
        Select select = new Select(expiryDropdown);
        select.selectByVisibleText(visibleText);
    }

    /**
     * Returns the currently selected expiry option text
     */
    public String getSelectedExpiry() {
        Select select = new Select(expiryDropdown);
        return select.getFirstSelectedOption().getText();
    }

    /**
     * Returns all available expiry options as a list of strings
     */
    public java.util.List<String> getAllExpiryOptions() {
        Select select = new Select(expiryDropdown);
        java.util.List<String> options = new java.util.ArrayList<>();
        for (WebElement opt : select.getOptions()) {
            options.add(opt.getText().trim());
        }
        return options;
    }

    /**
     * Enters a custom expiry day value
     */
    public void enterCustomExpiry(String days) {
        wait.until(ExpectedConditions.visibilityOf(customExpiryInput));
        customExpiryInput.clear();
        customExpiryInput.sendKeys(days);
    }

    /**
     * Returns true if custom expiry input is displayed
     */
    public boolean isCustomExpiryVisible() {
        try {
            return customExpiryInput.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    /**
     * Checks / unchecks Allow Multiple Views checkbox
     */
    public void setAllowMultipleViews(boolean check) {
        boolean isChecked = allowMultipleViewsCheckbox.isSelected();
        if (check != isChecked) {
            allowMultipleViewsCheckbox.click();
        }
    }

    /**
     * Returns true if Allow Multiple Views is checked
     */
    public boolean isAllowMultipleViewsChecked() {
        return allowMultipleViewsCheckbox.isSelected();
    }

    /**
     * Checks / unchecks Generate Link with Password checkbox
     */
    public void setGenerateLinkWithPassword(boolean check) {
        boolean isChecked = generateLinkWithPasswordCheckbox.isSelected();
        if (check != isChecked) {
            generateLinkWithPasswordCheckbox.click();
        }
    }

    /**
     * Returns true if Generate Link with Password checkbox is checked
     */
    public boolean isGenerateLinkWithPasswordChecked() {
        return generateLinkWithPasswordCheckbox.isSelected();
    }

    /**
     * Checks the captcha checkbox
     */
    public void checkCaptcha() {
        if (!captchaCheckbox.isSelected()) {
            captchaCheckbox.click();
        }
    }

    /**
     * Returns true if captcha is checked
     */
    public boolean isCaptchaChecked() {
        return captchaCheckbox.isSelected();
    }

    /**
     * Clicks the Create Secret Link button
     */
    public void clickCreateSecretLink() {
        wait.until(ExpectedConditions.elementToBeClickable(createSecretLinkButton)).click();
    }

    /**
     * Returns the generated secret link text/URL
     */
    public String getGeneratedSecretLink() {
        wait.until(ExpectedConditions.visibilityOf(generatedSecretLink));
        return generatedSecretLink.getText().trim();
    }

    /**
     * Returns true if the generated secret link is displayed
     */
    public boolean isSecretLinkGenerated() {
        try {
            wait.until(ExpectedConditions.visibilityOf(generatedSecretLink));
            return generatedSecretLink.isDisplayed()
                    && !generatedSecretLink.getText().trim().isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Returns the validation/error message text
     */
    public String getValidationMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOf(validationMessage));
            return validationMessage.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Returns the message displayed below Create Secret Link button
     * (e.g. *You able to use this link once.)
     */
    public String getMultipleViewsMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOf(multipleViewsMessage));
            return multipleViewsMessage.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Uploads a file using the file input element
     */
    public void attachFile(String absoluteFilePath) {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("fileUpload")));
        fileUploadInput.sendKeys(absoluteFilePath);
    }

    /**
     * Clicks the Attach Files button
     */
    public void clickAttachFiles() {
        wait.until(ExpectedConditions.elementToBeClickable(attachFilesButton)).click();
    }

    /**
     * Clicks the Create New Secret Link button from the success screen
     */
    public void clickCreateNewSecretLink() {
        wait.until(ExpectedConditions.elementToBeClickable(createNewSecretLinkButton)).click();
    }

    /**
     * Returns the current page URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Returns the current page title
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Full form fill helper — fills body, sets expiry, captcha and submits
     */
    public void fillFormAndSubmit(String bodyText, String expiry, boolean multipleViews) {
        enterSecretBody(bodyText);
        selectExpiry(expiry);
        setAllowMultipleViews(multipleViews);
        checkCaptcha();
        clickCreateSecretLink();
    }
}
