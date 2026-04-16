package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CategoryPage extends BasePage {

    public CategoryPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//a[normalize-space()='Laptops & Notebooks']")
    WebElement link_Laptops;

    @FindBy(xpath = "//a[normalize-space()='Show All Laptops & Notebooks']")
    WebElement link_ShowAll;

    @FindBy(xpath = "//a[normalize-space()='HP LP3065']")
    WebElement product_HP;

   
   /*  //@FindBy(xpath = "//button[contains(@title,'Add')]")
    @FindBy(xpath = "//button[@id='button-cart']")
    WebElement btn_AddToCart;
    * 
    * 
    * public void clickLaptopsAndNotebooks() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement laptops = wait.until(ExpectedConditions.visibilityOf(link_Laptops));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", laptops);

        wait.until(ExpectedConditions.elementToBeClickable(laptops));

        laptops.click();
    }*/ //esyte de abajp me lo ayudo copilot tuve que importar By
    public void clickLaptopsAndNotebooks() {
        By laptops = By.xpath("//a[normalize-space()='Laptops & Notebooks']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        for (int i = 0; i < 3; i++) {
            try {
                WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(laptops));

                // Scroll seguro para Firefox
                ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block: 'center'});", el);

                // Ahora sí, Actions sin error
                Actions act = new Actions(driver);
                act.moveToElement(el).pause(Duration.ofMillis(200)).click().perform();

                return;
            } catch (StaleElementReferenceException e) {
                System.out.println("Elemento stale, reintentando...");
            }
        }
    }

    /*public void clickShowAll() {
        link_ShowAll.click();
    }*/
    public void clickShowAll() {
        By showAll = By.xpath("//a[normalize-space()='Show All Laptops & Notebooks']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(showAll));
        el.click();
    }
   
    public void selectHPProduct() {
        // Navigate to the correct category
        //driver.findElement(By.linkText("Desktops")).click();
        //driver.findElement(By.linkText("Show All Desktops")).click();

        By hp = By.xpath("//a[normalize-space()='HP LP3065']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Wait for presence first
        WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(hp));

        // Scroll to center (Firefox-safe)
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block: 'center'});", el);

        try {
            el.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
        }
    }
   
}

