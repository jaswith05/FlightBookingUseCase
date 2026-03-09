package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PurchasePage {
    WebDriver driver;

    By header = By.tagName("h2");
    By inputName = By.id("inputName");
    By inputAddress = By.id("address");
    By inputCardNum = By.id("creditCardNumber");
    By purchaseBtn = By.cssSelector(".btn-primary");

    public PurchasePage(WebDriver driver) { this.driver = driver; }

    public String getHeaderText() { return driver.findElement(header).getText(); }

    public void fillBookingDetails(String name, String address, String card) {
        driver.findElement(inputName).sendKeys(name);
        driver.findElement(inputAddress).sendKeys(address);
        driver.findElement(inputCardNum).sendKeys(card);
    }

    public void clickPurchase() { driver.findElement(purchaseBtn).click(); }
}