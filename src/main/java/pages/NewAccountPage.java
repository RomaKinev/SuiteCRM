package pages;

import dto.Account;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.*;

@Log4j2
public class NewAccountPage extends BasePage {

    public NewAccountPage(WebDriver driver) {
        super(driver);
    }

    public NewAccountPage openCreateAccountPage() {
        log.info("Opening New Account Page");
        driver.get("https://demo.suiteondemand.com/index.php?module=Accounts&action=EditView&return_module=Accounts&return_action=DetailView");
        return this;
    }

    public NewAccountPage isPageOpen() {
        wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//div[@id='EditView_tabs']/following-sibling::div[@class='buttons']/input[@title='Save']")));
        return this;
    }

    public NewAccountPage createNewAccount(Account account) {
        log.info("Creating New Account with name '{}'", account.getName());
        new Input(driver, "Name").write(account.getName());
        new Input(driver, "Office Phone").write(account.getPhone());
        new Input(driver, "Fax").write(account.getFax());
        new Input(driver, "Website").write(account.getWebsite());
        new EmailAddressWidget(driver, "Accounts", "0", "11")
                .getRow(0)
                .setEmail(account.getEmail())
                .setOptedOut(true);
        new AddresTextarea(driver, "Billing Address", "Street").write(account.getStreet());
        new Input(driver, "Billing Address", "City").writeAddress(account.getCity());
        new Input(driver, "Billing Address", "State/Region").writeAddress(account.getRegion());
        new Input(driver, "Billing Address", "Postal Code").writeAddress(account.getZipcode());
        new Input(driver, "Billing Address", "Country").writeAddress(account.getCountry());
        new AddresTextarea(driver, "Shipping Address", "Street").write(account.getStreet2());
        new Input(driver, "Shipping Address", "City").writeAddress(account.getCity2());
        new Input(driver, "Shipping Address", "State/Region").writeAddress(account.getRegion2());
        new Input(driver, "Shipping Address", "Postal Code").writeAddress(account.getZipcode2());
        new Input(driver, "Shipping Address", "Country").writeAddress(account.getCountry2());
        new TextArea(driver, "Description").write(account.getDescription());
        new Select(driver, "Type").select(account.getType());
        new Select(driver, "Industry").select(account.getIndustry());
        return this;
    }

    public void saveNewAccount() {
        log.info("Saving New Account");
        driver.findElement(By.xpath("//div[@id='EditView_tabs']/following-sibling::div[@class='buttons']/input[@title='Save']")).click();
    }
}
