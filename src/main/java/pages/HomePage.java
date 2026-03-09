package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class HomePage {
    WebDriver driver;

    By departureDropdown = By.name("fromPort");
    By destinationDropdown = By.name("toPort");
    By findFlightsButton = By.cssSelector("input[type='submit']");

    public HomePage(WebDriver driver) { this.driver = driver; }

    public void selectCities(String from, String to) {
        new Select(driver.findElement(departureDropdown)).selectByValue(from);
        new Select(driver.findElement(destinationDropdown)).selectByValue(to);
    }

    public void clickFindFlights() {
        driver.findElement(findFlightsButton).click();
    }
}