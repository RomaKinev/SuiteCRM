package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

@Log4j2
public class RadioButton {

    private final WebDriver driver;
    private final String label;

    public RadioButton(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void select() {
        select(0);
    }

    public void select(int index) {
        log.info("Selecting radio button at index {}", index);
        WebElement radio = getAll().get(index);
        if (!radio.isSelected()) {
            radio.click();
        }
    }

    public void select(String optionLabel) {
        driver.findElement(By.xpath(
                String.format("//label[contains(text(), '%s')]//following::input[@type='radio']" +
                                "[following-sibling::label[contains(text(), '%s')] or " +
                                "preceding-sibling::label[contains(text(), '%s')]]",
                        label, optionLabel, optionLabel))).click();
    }

    public boolean isSelected(int index) {
        return getAll().get(index).isSelected();
    }

    public int count() {
        return getAll().size();
    }

    private List<WebElement> getAll() {
        return driver.findElements(By.xpath(
                String.format("//label[contains(text(), '%s')]//following::input[@type='radio']", label)));
    }
}
