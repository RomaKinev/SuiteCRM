package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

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
        WebElement rowEl = driver.findElement(By.id(module + moduleId + "emailAddressRow" + index));
        return new EmailAddressRow(driver, rowEl);
    }

    public List<EmailAddressRow> getAllRows() {
        return driver.findElements(ROWS).stream()
                .map(el -> new EmailAddressRow(driver, el))
                .collect(Collectors.toList());
    }

    public int getRowCount() {
        return driver.findElements(ROWS).size();
    }

    public EmailAddressWidget clickAddEmail() {
        int rowsBefore = getRowCount();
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
