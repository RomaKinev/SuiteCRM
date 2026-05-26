package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

public class Checkbox {

    WebDriver driver;
    String label;

    public Checkbox(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void click() {
        driver.findElement(By.xpath(String.format("//label[contains(text(), '%s')]//ancestor::div[contains(@id, 'emailAddressRow0')]//input[@title = 'Opt Out']", label))).click();
    }

    public boolean isDisplayed() {
        try {
            return driver.findElement(By.xpath(String.format("//label[contains(text(), '%s')]//ancestor::div[contains(@id, 'emailAddressRow0')]//input[@title = 'Opt Out']", label))).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
}
