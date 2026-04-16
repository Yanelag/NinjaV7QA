package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import testBase.BaseClass;
import utilities.RetryAnalyzer;

public class TC01_LaunchApplication extends BaseClass {

    @Test(groups = {"sanity","regression"}, retryAnalyzer = utilities.RetryAnalyzer.class)
    void testLaunchApplication() {

        log.info("===== Starting TC01_LaunchApplication =====");

        try {
            log.debug("Initializing HomePage object");
            HomePage hp = new HomePage(getDriver());

            log.debug("Fetching page title from WebDriver");
            String title = getDriver().getTitle();

            log.info("Validating page title");
            log.debug("Expected: 'Your store of fun' | Actual: '" + title + "'");

            Assert.assertEquals(title, "Your store of fun");

            log.info("Title validation PASSED");

        } catch (AssertionError ae) {
            log.error("Assertion FAILED: Page title did not match expected value", ae);
            log.warn("RetryAnalyzer will retry this test if configured");
            throw ae; // rethrow so TestNG marks it as failed
        } catch (Exception e) {
            log.error("Unexpected exception occurred during test execution", e);
            throw e;
        }

        log.info("===== Finished TC01_LaunchApplication =====");
    }
}