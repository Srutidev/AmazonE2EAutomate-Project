package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchResultsPage {

	WebDriver driver;
    WebDriverWait wait;

    private By firstAddToCartButton = By.xpath("//button[@id='a-autoid-1-announce']");
    private By cartLink = By.id("nav-cart");

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void addFirstProductToCart() {
        WebElement addButton = wait.until(ExpectedConditions.elementToBeClickable(firstAddToCartButton));
        addButton.click();
    }

    public void goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
    }
}
