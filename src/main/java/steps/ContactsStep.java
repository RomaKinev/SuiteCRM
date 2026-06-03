package steps;

import dto.Contacts;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import pages.NewContactsPage;

@Log4j2
public class ContactsStep {

    WebDriver driver;
    NewContactsPage newContactsPage;

    public ContactsStep(WebDriver driver) {
        this.driver = driver;
        newContactsPage = new NewContactsPage(driver);
    }

    public void createNewContact(Contacts contacts) {
        log.info("Creating new contact with data: {}", contacts.getFirstName());
        newContactsPage.open()
                .isPageOpen()
                .createNewContact(contacts)
                .saveNewContact();
    }
}
