package tests;

import dto.Contacts;
import org.testng.Assert;
import org.testng.annotations.Test;

import static dto.ContactsFactory.getContacts;

public class AddContactsTest extends BaseTest{

    Contacts contacts = getContacts(
            "Employee"
    );

    @Test
    public void checkAddContacts(){
        loginStep.auth("will", "will");
        contactsStep.createNewContact(contacts);
        Assert.assertEquals(infoPage.getTitle().toLowerCase(),
                contacts.getFirstName().toLowerCase() + " " + contacts.getLastName().toLowerCase());
    }
}
