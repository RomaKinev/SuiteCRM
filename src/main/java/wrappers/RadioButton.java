package wrappers;

import org.openqa.selenium.WebDriver;

public class RadioButton {

    WebDriver driver;
    String label;

    public RadioButton(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }


}
