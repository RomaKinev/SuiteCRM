package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckAccount extends BasePage {

    public CheckAccount(WebDriver driver) {
        super(driver);
    }

    public String getAccountTitle() {
        return driver.findElement(By.cssSelector("h2.module-title-text")).getText().trim();
    }
}
