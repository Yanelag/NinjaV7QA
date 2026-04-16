package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseClass;
import utilities.DataProviders;
import utilities.RetryAnalyzer;

public class TC02_Login extends BaseClass {

    @Test(
        groups = {"sanity","regression","datadriven"},
        dataProvider = "LoginData",
        dataProviderClass = DataProviders.class,
        retryAnalyzer = utilities.RetryAnalyzer.class
    )
    void testLogin(String email, String pwd) {

        log.info("===== Starting TC02_Login Test =====");
        log.debug("Test Data -> Email: " + email + " | Password: " + pwd);

        try {
            log.debug("Initializing HomePage");
            HomePage hp = new HomePage(getDriver());

            log.info("Navigating to Login Page");
            hp.clickMyAccount();
            hp.goToLogin();

            log.debug("Initializing LoginPage");
            LoginPage lp = new LoginPage(getDriver());

            log.info("Entering login credentials");
            lp.setEmail(email);
            lp.setPwd(pwd);

            log.debug("Clicking Login button");
            lp.clickLogin();

            log.debug("Initializing AccountPage");
            AccountPage ap = new AccountPage(getDriver());

            log.debug("Checking if My Account confirmation element is displayed");
            boolean status = ap.getMyAccountConfirmation().isDisplayed();

            log.info("Validating login result");

            if (status) {
                log.info("Login successful — proceeding with logout steps");

                ap.clickMyAccountDropDown();
                ap.clickLogout();

                log.debug("Logout completed successfully");
                Assert.assertTrue(true);

            } else {
                log.error("Login FAILED — My Account confirmation not displayed");
                Assert.assertTrue(false);
            }

        } catch (AssertionError ae) {
            log.error("Assertion FAILED in TC02_Login", ae);
            log.warn("RetryAnalyzer will retry this test if configured");
            throw ae;

        } catch (Exception e) {
            log.error("Unexpected exception occurred during TC02_Login execution", e);
            throw e;
        }

        log.info("===== Finished TC02_Login Test =====");
    }
}