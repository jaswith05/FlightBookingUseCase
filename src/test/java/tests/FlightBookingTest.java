package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.FlightsPage;
import pages.HomePage;
import pages.PurchasePage;

public class FlightBookingTest extends BaseTest {

    @Test
    public void testSuccessfulFlightBooking() {
        HomePage home = new HomePage(driver);
        FlightsPage flights = new FlightsPage(driver);
        PurchasePage purchase = new PurchasePage(driver);

        home.selectCities("Paris", "London");
        
        home.clickFindFlights();

        Assert.assertTrue(flights.areFlightsDisplayed(), "Flight list not displayed!");

        flights.chooseFlight();

        Assert.assertTrue(purchase.getHeaderText().contains("Your flight from"), "Purchase page not loaded!");

        purchase.fillBookingDetails("John Doe", "123 Lane, NY", "1234567890123456");

        purchase.clickPurchase();

        String confirmation = driver.findElement(org.openqa.selenium.By.tagName("h1")).getText();
        Assert.assertEquals(confirmation, "Thank you for your purchase today!", "Booking failed!");
        
        System.out.println("Flight booking was completed successfully.");
    }
}