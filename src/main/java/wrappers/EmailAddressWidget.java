package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

@Log4j2
public class EmailAddressWidget {

    private static final By ROWS = By.cssSelector(".email-address-lines-container .email-address-line-container");
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final String module;
    private final String moduleId;
    private final String widgetId;

    public EmailAddressWidget(WebDriver driver, String module, String moduleId, String widgetId) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.module = module;
        this.moduleId = moduleId;
        this.widgetId = widgetId;
    }

    public EmailAddressRow getRow(int index) {
        log.info("Retrieving email address row at index {}", index);
        WebElement rowEl = driver.findElement(By.id(module + moduleId + "emailAddressRow" + index));
        return new EmailAddressRow(driver, rowEl);
    }

    public List<EmailAddressRow> getAllRows() {
        log.info("Retrieving all email address rows");
        return driver.findElements(ROWS).stream()
                .map(el -> new EmailAddressRow(driver, el))
                .collect(Collectors.toList());
    }

    public int getRowCount() {
        log.info("Retrieving email address row count");
        return driver.findElements(ROWS).size();
    }

    public EmailAddressWidget clickAddEmail() {
        int rowsBefore = getRowCount();
        log.info("Clicking add email button, expecting row count to increase from {}", rowsBefore);
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id(module + widgetId + "_email_widget_add"))).click();
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(ROWS, rowsBefore));
        return this;
    }

    public EmailAddressWidget fillFirstEmail(String email) {
        getRow(0).setEmail(email);
        return this;
    }

    public String getPrimaryEmail() {
        return getAllRows().stream()
                .filter(EmailAddressRow::isPrimary)
                .map(EmailAddressRow::getEmail)
                .findFirst()
                .orElse(null);
    }
}
