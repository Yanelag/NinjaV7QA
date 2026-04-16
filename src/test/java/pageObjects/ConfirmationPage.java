package pageObjects;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ConfirmationPage extends BasePage {

    WebDriverWait wait;

    public ConfirmationPage(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @FindBy(xpath = "//h1[normalize-space()='Your order has been placed!']")
    WebElement orderSuccessHeader;

    public boolean isOrderPlaced() {
        try {
            wait.until(ExpectedConditions.visibilityOf(orderSuccessHeader));
            return orderSuccessHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

/*package pageObjects;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ConfirmationPage extends BasePage {

    WebDriverWait wait;

    public ConfirmationPage(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @FindBy(xpath = "//h1[normalize-space()='Your order has been placed!']")
    WebElement orderSuccessHeader;

    public boolean isOrderPlaced() {
        try {
            wait.until(ExpectedConditions.visibilityOf(orderSuccessHeader));
            return orderSuccessHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ConfirmationPage extends BasePage {

    public ConfirmationPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//h1[normalize-space()='Your order has been placed!']")
    WebElement orderSuccessHeader;

    public boolean isOrderPlaced() {
        return orderSuccessHeader.isDisplayed();
    }
}*/
