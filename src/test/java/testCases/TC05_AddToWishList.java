package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.CategoryPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.ProductPage;
import testBase.BaseClass;
import utilities.RetryAnalyzer;

public class TC05_AddToWishList extends BaseClass {

    @Test(groups = {"regression"}, retryAnalyzer = utilities.RetryAnalyzer.class)
    void testAddToWishList() throws InterruptedException {

        log.info("===== Starting TC05_AddToWishList Test =====");

        try {
            // --- Login Flow ---
            log.debug("Initializing HomePage");
            HomePage hp = new HomePage(getDriver());

            log.info("Navigating to Login page");
            hp.clickMyAccount();
            hp.goToLogin();

            log.debug("Initializing LoginPage");
            LoginPage lp = new LoginPage(getDriver());

            log.info("Entering login credentials");
            lp.setEmail("yanelag2015@gmail.com");
            lp.setPwd("yanelaQA2026");

            log.debug("Submitting login form");
            lp.clickLogin();

            // --- Category Navigation ---
            log.debug("Initializing CategoryPage");
            CategoryPage cp = new CategoryPage(getDriver());

            log.info("Navigating to Laptops & Notebooks");
            cp.clickLaptopsAndNotebooks();

            log.debug("Clicking 'Show All'");
            cp.clickShowAll();

            log.debug("Waiting briefly for product list to load");
            Thread.sleep(500);

            log.info("Selecting HP product");
            cp.selectHPProduct();

            // --- Product Page ---
            log.debug("Initializing ProductPage");
            ProductPage pp = new ProductPage(getDriver());

            log.info("Clicking Add to Wishlist");
            pp.clickAddToWishList();

            log.debug("Checking if wishlist success message is displayed");
            boolean status = pp.isSuccessMessageDisplayed();

            log.debug("Success message status: " + status);
            Assert.assertTrue(status, "Wishlist message not shown.");

            log.info("Wishlist validation PASSED");

        } catch (AssertionError ae) {
            log.error("Assertion FAILED in TC05_AddToWishList", ae);
            log.warn("RetryAnalyzer will retry this test if configured");
            throw ae;

        } catch (Exception e) {
            log.error("Unexpected exception occurred during TC05_AddToWishList execution", e);
            throw e;
        }

        log.info("===== Finished TC05_AddToWishList Test =====");
    }
}