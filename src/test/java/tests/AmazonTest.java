package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import pages.CartPage;
import pages.HomePage;
import pages.SearchResultsPage;
import utils.DriverFactory;
import utils.ExtentManager;

public class AmazonTest {

	WebDriver driver;
    ExtentReports extent;
    ExtentTest test;

    @BeforeClass
    public void setupReport() {
        extent = ExtentManager.getInstance();
    }

    @BeforeMethod
    public void setupDriver() {
        driver = DriverFactory.getDriver();
    }

    @DataProvider(name = "products")
    public Object[][] products() {
        return new Object[][] {
                {"iphone 15"},
                {"samsung galaxy"},
                {"oneplus 12"}
        };
    }

    @Test(dataProvider = "products")
    public void searchAndAddToCart(String product) {
        test = extent.createTest("Search and Add to Cart: " + product);

        HomePage home = new HomePage(driver);
        home.openAmazon();
        home.searchProduct(product);

        SearchResultsPage results = new SearchResultsPage(driver);
        results.addFirstProductToCart();
        results.goToCart();
        CartPage cart = new CartPage(driver);
        Assert.assertTrue(cart.isCartDisplayed(), "Cart page not displayed!");

        test.pass("Product added to cart successfully: " + product);
    }

    @AfterMethod
    public void teardown() {
        DriverFactory.quitDriver();
    }

    @AfterClass
    public void flushReport() {
        extent.flush();
    }
}
