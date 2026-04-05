package pages;
import org.openqa.selenium.*;

public class SearchPage {
    WebDriver driver;

    By from = By.id("from");
    By to = By.id("to");
    By searchBtn = By.id("searchBtn");

    public SearchPage(WebDriver driver){
        this.driver = driver;
    }

    public void search(String src, String dest){
        driver.findElement(from).sendKeys(src);
        driver.findElement(to).sendKeys(dest);
        driver.findElement(searchBtn).click();
    }
}
