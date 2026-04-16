package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AffiliatePage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseClass;
import utilities.RetryAnalyzer;

public class TC06_AddAffiliate extends BaseClass {

    @Test(groups = {"regression"}, retryAnalyzer = utilities.RetryAnalyzer.class)
    void testAddAffiliate() throws InterruptedException {

        log.info("===== Starting TC06_AddAffiliate Test =====");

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

            // --- Affiliate Page ---
            log.debug("Initializing AffiliatePage");
            AffiliatePage ap = new AffiliatePage(getDriver());

            log.info("Navigating to Affiliate form");
            ap.navigateToAffiliateForm();

            log.info("Filling affiliate details");
            ap.fillAffiliateDetails(
                    "Walmart",
                    "https://www.walmart.com/",
                    "789101",
                    "Yanela Gonzalez Gonzalez"
            );

            log.debug("Checking if affiliate was added successfully");
            boolean status = ap.isAffiliateAdded();

            log.debug("Affiliate added status: " + status);
            Assert.assertTrue(status, "Affiliate details not added successfully.");

            log.info("Affiliate addition validation PASSED");

        } catch (AssertionError ae) {
            log.error("Assertion FAILED in TC06_AddAffiliate", ae);
            log.warn("RetryAnalyzer will retry this test if configured");
            throw ae;

        } catch (Exception e) {
            log.error("Unexpected exception occurred during TC06_AddAffiliate execution", e);
            throw e;
        }

        log.info("===== Finished TC06_AddAffiliate Test =====");
    }
}