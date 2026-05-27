package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import wrappers.*;


public class NewAccountPage extends BasePage {

    public NewAccountPage(WebDriver driver) {
        super(driver);
    }

    public void login() {
        driver.get("https://demo.suiteondemand.com/index.php?module=Users&action=Login");
        driver.findElement(By.id("user_name")).sendKeys("will");
        driver.findElement(By.id("username_password")).sendKeys("will");
        driver.findElement(By.cssSelector("[title='Log In']")).click();
    }

    public void openCreateAccountPage() {
        driver.get("https://demo.suiteondemand.com/index.php?module=Accounts&action=EditView&return_module=Accounts&return_action=DetailView");
    }

    public void createNewAccount(String name, String phone, String fax, String website, String email, String street,
                                 String city, String region, String zipcode, String country, String street2, String city2,
                                 String region2, String zipcode2, String country2, String description, String type, String industry) {
        new Input(driver, "Name").write(name);
        new Input(driver, "Office Phone").write(phone);
        new Input(driver, "Fax").write(fax);
        new Input(driver, "Website").write(website);
        new Email(driver, "Email Address").write(email);
        new Checkbox(driver, "Opted Out").isDisplayed();
        new Checkbox(driver, "Opted Out").click();
        new AddresTextarea(driver, "Billing Address", "Street").write(street);
        new Input(driver, "Billing Address", "City").writeAddress(city);
        new Input(driver, "Billing Address", "State/Region").writeAddress(region);
        new Input(driver, "Billing Address", "Postal Code").writeAddress(zipcode);
        new Input(driver, "Billing Address", "Country").writeAddress(country);
        new AddresTextarea(driver, "Shipping Address", "Street").write(street2);
        new Input(driver, "Shipping Address", "City").writeAddress(city2);
        new Input(driver, "Shipping Address", "State/Region").writeAddress(region2);
        new Input(driver, "Shipping Address", "Postal Code").writeAddress(zipcode2);
        new Input(driver, "Shipping Address", "Country").writeAddress(country2);
        new TextArea(driver, "Description").write(description);
        new Select(driver, "Type").select(type);
        new Select(driver, "Industry").select(industry);
    }

    public void saveNewAccount() {
        driver.findElement(By.xpath("//div[@id='EditView_tabs']/following-sibling::div[@class='buttons']/input[@title='Save']")).click();
    }
}
