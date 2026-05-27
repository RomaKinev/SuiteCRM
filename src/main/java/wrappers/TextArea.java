package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TextArea {

    WebDriver driver;
    String label;

    public TextArea(WebDriver driver, String description) {
        this.driver = driver;
        this.label = description;
    }

    public void write(String text) {
        driver.findElement(By.xpath(String.format("//div[contains(text(), '%s')]/parent::div//textarea", label))).sendKeys(text);
    }
}
