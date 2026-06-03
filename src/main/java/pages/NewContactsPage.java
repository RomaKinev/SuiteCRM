package pages;

import dto.Contacts;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.*;

@Log4j2
public class NewContactsPage extends BasePage {

    public NewContactsPage(WebDriver driver) {
        super(driver);
    }

    public NewContactsPage open() {
        log.info("Opening New Contacts page");
        driver.get("https://demo.suiteondemand.com/index.php?module=Contacts&action=EditView&return_module=Contacts&return_action=DetailView");
        return this;
    }

    public NewContactsPage isPageOpen() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[@class = 'module-title-text']")));
        return this;
    }

    public NewContactsPage createNewContact(Contacts contacts) {
        log.info("Creating new contact with data: {}", contacts.getFirstName());
        new Input(driver, "First Name").write(contacts.getFirstName());
        new Input(driver, "Last Name").write(contacts.getLastName());
        new Input(driver, "Office Phone").write(contacts.getOfficePhone());
        new Input(driver, "Mobile").write(contacts.getPhone());
        new Input(driver, "Job Title").write(contacts.getJobTitle());
        new Input(driver, "Fax").write(contacts.getFax());
        new EmailAddressWidget(driver, "Contacts", "0", "11")
                .getRow(0)
                .setEmail(contacts.getEmail())
                .setOptedOut(true);
        new AddresTextarea(driver, "Primary Address", "Address").write(contacts.getAddress());
        new Input(driver, "Primary Address", "City").writeAddress(contacts.getCity());
        new Input(driver, "Primary Address", "State/Region").writeAddress(contacts.getRegion());
        new Input(driver, "Primary Address", "Postal Code").writeAddress(contacts.getZipcode());
        new Input(driver, "Primary Address", "Country").writeAddress(contacts.getCountry());
        new AddresTextarea(driver, "Other Address", "Other Address").write(contacts.getAddress2());
        new Input(driver, "Other Address", "City").writeAddress(contacts.getCity2());
        new Input(driver, "Other Address", "State/Region").writeAddress(contacts.getRegion2());
        new Input(driver, "Other Address", "Postal Code").writeAddress(contacts.getZipcode2());
        new Input(driver, "Other Address", "Country").writeAddress(contacts.getCountry2());
        new TextArea(driver, "Description").write(contacts.getDescription());
        new Select(driver, "Lead Source").select(contacts.getSource());
        return this;
    }

    public void saveNewContact() {
        log.info("Saving new contact");
        driver.findElement(By.xpath("//div[@id='EditView_tabs']/following-sibling::div[@class='buttons']/input[@title='Save']")).click();
    }
}
