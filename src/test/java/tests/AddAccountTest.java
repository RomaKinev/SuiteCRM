package tests;

import dto.Account;
import org.testng.Assert;
import org.testng.annotations.Test;

import static dto.AccountFactory.getAccount;
import static org.testng.Assert.assertEquals;


public class AddAccountTest extends BaseTest {

    Account account = getAccount(
            "Integrator",
            "Energy"
    );

    @Test
    public void checkAddAccount() {
        loginStep.auth("will", "will");
        accountStep.createAccount(account);
        assertEquals(infoPage.getTitle().toLowerCase(), account.getName().toLowerCase());
    }
}
