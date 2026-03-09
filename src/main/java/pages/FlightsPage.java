package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FlightsPage {
    WebDriver driver;

    By flightRows = By.tagName("tr");
    By chooseFlightButton = By.cssSelector("tr:nth-child(1) .btn-small");

    public FlightsPage(WebDriver driver) { this.driver = driver; }

    public boolean areFlightsDisplayed() {
        return driver.findElements(flightRows).size() > 1;
    }

    public void chooseFlight() {
        driver.findElement(chooseFlightButton).click();
    }
}