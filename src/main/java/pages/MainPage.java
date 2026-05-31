package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPage extends BasePage{

    public MainPage(WebDriver driver) {
        super(driver);
    }

    public MainPage isPageOpen(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1")));
        return this;
    }
}
