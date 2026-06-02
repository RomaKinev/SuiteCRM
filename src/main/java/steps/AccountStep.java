package steps;

import dto.Account;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import pages.NewAccountPage;

@Log4j2
public class AccountStep {

    WebDriver driver;
    NewAccountPage newAccountPage;

    public AccountStep(WebDriver driver) {
        this.driver = driver;
        newAccountPage = new NewAccountPage(driver);
    }

    public void createAccount(Account account) {
        log.info("Creating new account with data: {}", account.getName());
        newAccountPage.openCreateAccountPage()
                .isPageOpen()
                .createNewAccount(account)
                .saveNewAccount();
    }
}
