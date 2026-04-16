package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.CategoryPage;
import pageObjects.ProductPage;
import testBase.BaseClass;
import utilities.RetryAnalyzer;

public class TC03_AddToCart extends BaseClass {

    @Test(groups = {"sanity","regression"}, retryAnalyzer = utilities.RetryAnalyzer.class)
    public void testAddToCart() throws InterruptedException {

        log.info("===== Starting TC03_AddToCart Test =====");

        try {
            log.debug("Initializing CategoryPage");
            CategoryPage cp = new CategoryPage(getDriver());

            log.info("Navigating to Laptops & Notebooks category");
            cp.clickLaptopsAndNotebooks();

            log.debug("Clicking 'Show All' under Laptops & Notebooks");
            cp.clickShowAll();

            log.debug("Waiting briefly for product list to load");
            Thread.sleep(500);

            log.info("Selecting HP product");
            cp.selectHPProduct();

            log.debug("Initializing ProductPage");
            ProductPage pp = new ProductPage(getDriver());

            log.info("Setting delivery date");
            pp.setDeliveryDate();

            log.info("Clicking Add to Cart");
            pp.clickAddToCart();

            log.debug("Checking if success message is displayed");
            boolean status = pp.isSuccessMessageDisplayed();

            log.debug("Success message status: " + status);
            Assert.assertTrue(status, "Add to Cart Failed!");

            log.info("Add to Cart validation PASSED");

        } catch (AssertionError ae) {
            log.error("Assertion FAILED in TC03_AddToCart", ae);
            log.warn("RetryAnalyzer will retry this test if configured");
            throw ae;

        } catch (Exception e) {
            log.error("Unexpected exception occurred during TC03_AddToCart execution", e);
            throw e;
        }

        log.info("===== Finished TC03_AddToCart Test =====");
    }
}