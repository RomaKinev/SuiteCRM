package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

@Log4j2
public class EmailAddressRow {

    private static final By EMAIL_INPUT = By.cssSelector("input[type='email'].form-control");
    private static final By PRIMARY_RADIO = By.cssSelector("input.email-address-primary-flag");
    private static final By OPT_OUT_CHKBOX = By.cssSelector("input.email-address-opt-out-flag");
    private static final By INVALID_CHKBOX = By.cssSelector("input.email-address-invalid-flag");
    private static final By REMOVE_BUTTON = By.cssSelector("button.email-address-remove-button");
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final WebElement rowContainer;

    public EmailAddressRow(WebDriver driver, WebElement rowContainer) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.rowContainer = rowContainer;
    }

    public String getEmail() {
        log.info("Retrieving email from row container");
        return rowContainer.findElement(EMAIL_INPUT).getAttribute("value");
    }

    public EmailAddressRow setEmail(String email) {
        log.info("Setting email '{}' in row container", email);
        WebElement input = rowContainer.findElement(EMAIL_INPUT);
        input.clear();
        input.sendKeys(email);
        return this;
    }

    public EmailAddressRow selectAsPrimary() {
        WebElement radio = rowContainer.findElement(PRIMARY_RADIO);
        if (!radio.isSelected()) {
            radio.click();
        }
        return this;
    }

    public boolean isPrimary() {
        log.info("Checking if row container is primary");
        return rowContainer.findElement(PRIMARY_RADIO).isSelected();
    }

    public boolean isOptedOut() {
        return rowContainer.findElement(OPT_OUT_CHKBOX).isSelected();
    }

    public EmailAddressRow setOptedOut(boolean optOut) {
        log.info("Setting opted out status to {} in row container", optOut);
        setCheckbox(rowContainer.findElement(OPT_OUT_CHKBOX), optOut);
        return this;
    }

    public boolean isInvalid() {
        return rowContainer.findElement(INVALID_CHKBOX).isSelected();
    }

    public EmailAddressRow setInvalid(boolean invalid) {
        setCheckbox(rowContainer.findElement(INVALID_CHKBOX), invalid);
        return this;
    }

    public void remove() {
        rowContainer.findElement(REMOVE_BUTTON).click();
    }

    public WebElement getRowContainer() {
        return rowContainer;
    }

    private void setCheckbox(WebElement checkbox, boolean desired) {
        log.info("Setting checkbox state to {} for element in row container", desired);
        if (checkbox.isSelected() != desired) {
            checkbox.click();
        }
    }
}
