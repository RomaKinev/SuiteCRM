package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InfoPage extends BasePage {

    public InfoPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return driver.findElement(By.cssSelector("h2.module-title-text")).getText().trim();
    }
}
