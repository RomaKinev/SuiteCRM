package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

@Log4j2
public class TextArea {

    WebDriver driver;
    String label;

    public TextArea(WebDriver driver, String description) {
        this.driver = driver;
        this.label = description;
    }

    public void write(String text) {
        log.info("Writing text '{}' into textarea with label '{}'", text, label);
        driver.findElement(By.xpath(String.format("//div[contains(text(), '%s')]/parent::div//textarea", label))).sendKeys(text);
    }
}
