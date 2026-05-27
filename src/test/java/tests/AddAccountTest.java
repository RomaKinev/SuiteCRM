package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.UUID;


public class AddAccountTest extends BaseTest {

    @Test
    public void checkAddAccount() throws InterruptedException {
        String accountName = UUID.randomUUID().toString().replaceAll("[^a-zA-Z0-9]", "").substring(0, 6);
        newAccountPage.login();
        newAccountPage.openCreateAccountPage();
        newAccountPage.createNewAccount(
                accountName,
                "+375291234567",
                "+375291234567",
                "www.onlinerb.by",
                "roma@roma.by",
                "street",
                "Brest",
                "Brest region",
                "123456",
                "Belarus",
                "Street2",
                "Minsk",
                "Minsk region",
                "123456",
                "Belarus",
                "test",
                "Integrator",
                "Energy");
        newAccountPage.saveNewAccount();
        Assert.assertEquals(checkAccount.getAccountTitle().toLowerCase(), accountName.toLowerCase());
    }
}
