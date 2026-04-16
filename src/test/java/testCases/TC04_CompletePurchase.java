package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.CategoryPage;
import pageObjects.CheckoutPage;
import pageObjects.ConfirmationPage;
import pageObjects.LoginPage;
import pageObjects.ProductPage;
import testBase.BaseClass;
import utilities.RetryAnalyzer;

public class TC04_CompletePurchase extends BaseClass {

    @Test(groups = {"sanity","regression"}, retryAnalyzer = utilities.RetryAnalyzer.class)
    public void testCompletePurchase() throws InterruptedException {

        log.info("===== Starting TC04_CompletePurchase Test =====");

        try {
            // --- Category Navigation ---
            log.debug("Initializing CategoryPage");
            CategoryPage cp = new CategoryPage(getDriver());

            log.info("Navigating to Laptops & Notebooks");
            cp.clickLaptopsAndNotebooks();

            log.debug("Clicking 'Show All' under Laptops & Notebooks");
            cp.clickShowAll();

            log.info("Selecting HP product");
            cp.selectHPProduct();

            // --- Product Page ---
            log.debug("Initializing ProductPage");
            ProductPage pp = new ProductPage(getDriver());

            log.info("Setting delivery date");
            pp.setDeliveryDate();

            log.info("Adding product to cart");
            pp.clickAddToCart();

            log.info("Proceeding to checkout");
            pp.clickCheckout();

            // --- Checkout Login ---
            log.debug("Initializing CheckoutPage");
            CheckoutPage cop = new CheckoutPage(getDriver());

            log.info("Clicking Login button inside checkout");
            cop.clickLogin();

            log.debug("Initializing LoginPage");
            LoginPage lp = new LoginPage(getDriver());

            log.info("Entering login credentials");
            lp.setEmail("yanelag2015@gmail.com");
            lp.setPwd("yanelaQA2026");

            log.debug("Submitting login form");
            lp.clickLogin();

            // --- Checkout Steps ---
            log.info("Completing checkout steps");
            cop.completeCheckout();

            // --- Confirmation ---
            log.debug("Initializing ConfirmationPage");
            ConfirmationPage confirmationPage = new ConfirmationPage(getDriver());

            log.info("Validating order placement");
            boolean status = confirmationPage.isOrderPlaced();

            log.debug("Order placed status: " + status);
            Assert.assertTrue(status, "Order placement failed!");

            log.info("Order placement validation PASSED");

        } catch (AssertionError ae) {
            log.error("Assertion FAILED in TC04_CompletePurchase", ae);
            log.warn("RetryAnalyzer will retry this test if configured");
            throw ae;

        } catch (Exception e) {
            log.error("Unexpected exception occurred during TC04_CompletePurchase execution", e);
            throw e;
        }

        log.info("===== Finished TC04_CompletePurchase Test =====");
    }
}