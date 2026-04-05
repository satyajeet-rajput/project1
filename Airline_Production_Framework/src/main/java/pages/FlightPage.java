package pages;
import org.openqa.selenium.*;

public class FlightPage {
    WebDriver driver;

    By firstFlight = By.cssSelector(".flight-result");

    public FlightPage(WebDriver driver){
        this.driver = driver;
    }

    public void selectFlight(){
        driver.findElement(firstFlight).click();
    }
}
