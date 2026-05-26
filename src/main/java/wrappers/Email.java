package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Email {

    WebDriver driver;
    String label;

    public Email(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void write(String text) {
        driver.findElement(By.xpath(String.format("//div[contains(text(),'%s')]//ancestor::div[@data-field='email1']//input[@name='Accounts0emailAddress0']", label))).sendKeys(text);
    }
}
