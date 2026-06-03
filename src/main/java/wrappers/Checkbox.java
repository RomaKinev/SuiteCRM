package wrappers;

import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

@Log4j2
@AllArgsConstructor
public class Checkbox {

    private final WebDriver driver;
    private final String label;

    public void click() {
        click(0);
    }

    public void click(int index) {
        log.info("Clicking checkbox with label '{}' at index {}", label, index);
        WebElement checkbox = getAll().get(index);
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    public void set(int index, boolean desired) {
        WebElement checkbox = getAll().get(index);
        if (checkbox.isSelected() != desired) {
            checkbox.click();
        }
    }

    public boolean isSelected(int index) {
        return getAll().get(index).isSelected();
    }

    public int count() {
        return getAll().size();
    }

    private List<WebElement> getAll() {
        return driver.findElements(By.xpath(
                String.format("//label[contains(text(), '%s')]//following::input[@type='checkbox']", label)));
    }
}
