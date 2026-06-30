package com.shareonce.pages;

import com.shareonce.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * ViewSecretPage - Page Object Model for the 'Viewing Secret' screen.
 * Used when opening a generated secret link.
 */
public class ViewSecretPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public ViewSecretPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(ConfigReader.getInt("explicit.wait")));
        PageFactory.initElements(driver, this);
    }

    // ── Locators ─────────────────────────────────────────────────────────────

    @FindBy(id = "txtViewPassword")
    private WebElement passwordInput;

    @FindBy(id = "btnViewSecret")
    private WebElement viewSecretButton;

    @FindBy(id = "lblSecretBody")
    private WebElement secretBodyLabel;

    @FindBy(id = "lblExpiredMessage")
    private WebElement expiredMessage;

    @FindBy(id = "lblAlreadyViewedMessage")
    private WebElement alreadyViewedMessage;

    @FindBy(id = "lblPasswordError")
    private WebElement passwordErrorMessage;

    // ── Actions ──────────────────────────────────────────────────────────────

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(passwordInput));
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    public void clickViewSecret() {
        wait.until(ExpectedConditions.elementToBeClickable(viewSecretButton)).click();
    }

    public String getSecretBodyText() {
        wait.until(ExpectedConditions.visibilityOf(secretBodyLabel));
        return secretBodyLabel.getText().trim();
    }

    public boolean isSecretBodyVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(secretBodyLabel));
            return secretBodyLabel.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getExpiredMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOf(expiredMessage));
            return expiredMessage.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public String getAlreadyViewedMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOf(alreadyViewedMessage));
            return alreadyViewedMessage.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public String getPasswordErrorMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOf(passwordErrorMessage));
            return passwordErrorMessage.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isPasswordPromptVisible() {
        try {
            return passwordInput.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
