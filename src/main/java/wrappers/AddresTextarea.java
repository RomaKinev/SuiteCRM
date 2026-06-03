package wrappers;

import lombok.AllArgsConstructor;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

@AllArgsConstructor
public class AddresTextarea {

    WebDriver driver;
    String labelAddress;
    String label;

    public void write(String text) {
        driver.findElement(By.xpath(String.format("//*[contains(text(), '%s')]//ancestor::" +
                "div[contains(@class, 'edit-view-field')]//label[contains(text(), '%s')]//ancestor" +
                "::tr//textarea", labelAddress, label))).sendKeys(text);
    }
}
