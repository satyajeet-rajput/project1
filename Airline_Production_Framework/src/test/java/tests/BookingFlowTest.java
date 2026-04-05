package tests;
import base.BaseTest;
import org.testng.annotations.Test;
import pages.SearchPage;
import pages.FlightPage;

public class BookingFlowTest extends BaseTest {

    @Test
    public void completeBookingFlow(){
        SearchPage sp = new SearchPage(driver);
        sp.search("PNQ","DEL");

        FlightPage fp = new FlightPage(driver);
        fp.selectFlight();
    }
}
