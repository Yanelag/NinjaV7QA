package pageObjects;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage extends BasePage {

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//input[@id='input-option-225']")
    WebElement input_DeliveryDate;
    
    
    //@FindBy(xpath = "//button[contains(@title,'Add')]")
    @FindBy(xpath = "//button[@id='button-cart']")
    WebElement btn_AddToCart;

    @FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']")
    WebElement alert_Success;
    
    @FindBy(xpath = "//a[@title='Checkout']//i[@class='fa-solid fa-share']")
    WebElement link_Checkout;
    
    
    @FindBy(xpath = "//button[contains(@title,'Wish')]")
   //@FindBy(xpath = "//div//button//i[@class='fa-solid fa-heart']")
    WebElement wishlistButton;

    @FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']")
    WebElement successMessage;
  
   
       public void setDeliveryDate() {
        LocalDate date = LocalDate.now().plusDays(5);
        String formattedDate = date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        scrollIntoView(input_DeliveryDate);
        input_DeliveryDate.clear();
        input_DeliveryDate.sendKeys(formattedDate);
    }
    
    public void clickAddToCart() throws InterruptedException {
    	// Scroll into view
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn_AddToCart);
        btn_AddToCart.click();
    }
    
    public void clickAddToWishList() {
        try {
            wishlistButton.click();  // normal Selenium click
        } catch (Exception e) {
            // Fix for Firefox: scroll element to center
            ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block: 'center'});", wishlistButton);

            // JS click fallback (bypasses pointer movement)
            ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", wishlistButton);
        }
        
    }

    public WebElement waitForSuccessAlert() {
        By alert = By.xpath("//div[contains(@class,'alert-success')]");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       // 1. Wait for the alert to exist in the DOM
        WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(alert));
        // 2. Scroll to center (Firefox-safe)
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", el);
        return el;
    }
    
    public boolean isSuccessMessageDisplayed() {
        try {
            WebElement success = waitForSuccessAlert();
            return success.getText().contains("Success");
        } catch (Exception e) {
            return false;
        }
    }

     private void scrollIntoView(WebElement element) {
     ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }
    
    /*public void clickCheckout() throws InterruptedException 
	{
    	        Thread.sleep(500);
				// Scroll into view
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", link_Checkout);

				// Optional: Add a small wait after scrolling to let it stabilize
				Thread.sleep(500);
                 // Now clear
				link_Checkout.click();
	}*/
    public void clickCheckout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait for the element to exist and be clickable
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(link_Checkout));

        // Scroll to CENTER (Firefox-safe)
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block: 'center'});", el);

        try {
            el.click(); // normal click
        } catch (Exception e) {
            // JS fallback (bypasses pointer movement)
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
        }
    }

    
}

