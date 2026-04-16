/*package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    public Properties p;

    // Use your preferred logger variable name
    public static Logger log = LogManager.getLogger(BaseClass.class);

    public static WebDriver getDriver() {
        return driver.get();
    }

    @BeforeClass(groups = {"sanity","regression","datadriven"})
    @Parameters({"os","browser"})
    public void openApp(String os, String br) throws IOException {

        log.info("===== Starting Test Class Execution =====");
        log.info("Operating System: " + os);
        log.info("Requested Browser: " + br);

        try {
            FileReader file = new FileReader(".//src//test//resources//config.properties");
            p = new Properties();
            p.load(file);
            log.debug("Config properties loaded successfully.");
        } 
        catch (Exception e) {
            log.error("Failed to load config.properties", e);
            throw e;
        }

        WebDriver localDriver = null;
        
        if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {
			DesiredCapabilities capabilities = new DesiredCapabilities();

			// os
			if (os.equalsIgnoreCase("windows")) {
				capabilities.setPlatform(Platform.WIN11);
			} else if (os.equalsIgnoreCase("mac")) {
				capabilities.setPlatform(Platform.MAC);
			} else {
				System.out.println("No matching os");
				return;
			}

			String gridURL = "http://localhost:4444/wd/hub"; // Update if needed
			//String gridURL = "http://192.168.86.78:4444/wd/hub"; // this will also work
			

			switch (br.toLowerCase()) {
			case "chrome":
				ChromeOptions chromeOptions = new ChromeOptions();
				localDriver = new RemoteWebDriver(URI.create(gridURL).toURL(), chromeOptions.merge(capabilities));
				break;

			case "firefox":
				FirefoxOptions firefoxOptions = new FirefoxOptions();
				localDriver = new RemoteWebDriver(URI.create(gridURL).toURL(), firefoxOptions.merge(capabilities));
				break;

			case "edge":
				EdgeOptions edgeOptions = new EdgeOptions();
				localDriver = new RemoteWebDriver(URI.create(gridURL).toURL(), edgeOptions.merge(capabilities));
				break;

			default:
				log.error("No matching browser found: {}", br);
				return;
			}

		}
		
		
		
		if (p.getProperty("execution_env").equalsIgnoreCase("local")) {
        
        

        try {
            switch (br.toLowerCase()) {
                case "chrome":
                    log.info("Launching Chrome browser");
                    localDriver = new ChromeDriver();
                    break;

                case "edge":
                    log.info("Launching Edge browser");
                    localDriver = new EdgeDriver();
                    break;

                case "firefox":
                    log.info("Launching Firefox browser");
                    localDriver = new FirefoxDriver();
                    break;

                default:
                    log.error("Invalid browser name provided: " + br);
                    return;
            }

            driver.set(localDriver);
            log.debug("WebDriver instance assigned to ThreadLocal.");

            getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            log.debug("Implicit wait set to 10 seconds.");

            String url = p.getProperty("appURL");
            log.info("Navigating to URL: " + url);

            getDriver().get(url);
            getDriver().manage().window().maximize();
            log.info("Browser window maximized.");

        } 
        catch (Exception e) {
            log.error("Error occurred while launching the browser or opening the application.", e);
            throw e;
        }
    }

    @AfterClass(groups = {"sanity","regression","datadriven" } )
    public void closeApp() {
        try {
            log.info("Closing the browser.");
            getDriver().quit();
            log.info("Browser closed successfully.");
        } 
        catch (Exception e) {
            log.error("Error occurred while closing the browser.", e);
        }
    }

    public String captureScreen(String tname) throws IOException {

        log.info("Capturing screenshot for test: " + tname);

        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";

        try {
            File sourceFile = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);
            File targetFile = new File(targetFilePath);

            sourceFile.renameTo(targetFile);

            log.info("Screenshot saved at: " + targetFilePath);
        } 
        catch (Exception e) {
            log.error("Failed to capture screenshot for: " + tname, e);
        }

        return targetFilePath;
    }
}*/
package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import org.openqa.selenium.remote.RemoteWebDriver;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    public Properties p;

    public static Logger log = LogManager.getLogger(BaseClass.class);

    public static WebDriver getDriver() {
        return driver.get();
    }

    @BeforeClass(groups = {"sanity","regression","datadriven"})
    @Parameters({"os","browser"})
    public void openApp(String os, String br) throws IOException {

        log.info("===== Starting Test Class Execution =====");
        log.info("Operating System: {}", os);
        log.info("Requested Browser: {}", br);

        try {
            FileReader file = new FileReader(".//src//test//resources//config.properties");
            p = new Properties();
            p.load(file);
            log.debug("Config properties loaded successfully.");
        } catch (Exception e) {
            log.error("Failed to load config.properties", e);
            throw e;
        }

        WebDriver localDriver = null;

        // ============================
        // REMOTE EXECUTION (SELENIUM GRID)
        // ============================
        if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {

            log.info("Execution Mode: REMOTE (Selenium Grid)");

            String gridURL = "http://localhost:4444/wd/hub";

            try {
                switch (br.toLowerCase()) {

                    case "chrome":
                        ChromeOptions chromeOptions = new ChromeOptions();
                        chromeOptions.setPlatformName(os.equalsIgnoreCase("windows") ? "Windows" : "MAC");
                        log.info("Launching Remote Chrome on Grid");
                        localDriver = new RemoteWebDriver(URI.create(gridURL).toURL(), chromeOptions);
                        break;

                    case "firefox":
                        FirefoxOptions firefoxOptions = new FirefoxOptions();
                        firefoxOptions.setPlatformName(os.equalsIgnoreCase("windows") ? "Windows" : "MAC");
                        log.info("Launching Remote Firefox on Grid");
                        localDriver = new RemoteWebDriver(URI.create(gridURL).toURL(), firefoxOptions);
                        break;

                    case "edge":
                        EdgeOptions edgeOptions = new EdgeOptions();
                        edgeOptions.setPlatformName(os.equalsIgnoreCase("windows") ? "Windows" : "MAC");
                        log.info("Launching Remote Edge on Grid");
                        localDriver = new RemoteWebDriver(URI.create(gridURL).toURL(), edgeOptions);
                        break;

                    default:
                        log.error("Invalid browser for remote execution: {}", br);
                        return;
                }

            } catch (Exception e) {
                log.error("Remote WebDriver initialization failed", e);
                throw e;
            }
        }

        // ============================
        // LOCAL EXECUTION
        // ============================
        if (p.getProperty("execution_env").equalsIgnoreCase("local")) {

            log.info("Execution Mode: LOCAL");

            try {
                switch (br.toLowerCase()) {
                    case "chrome":
                        log.info("Launching Chrome browser");
                        localDriver = new ChromeDriver();
                        break;

                    case "edge":
                        log.info("Launching Edge browser");
                        localDriver = new EdgeDriver();
                        break;

                    case "firefox":
                        log.info("Launching Firefox browser");
                        localDriver = new FirefoxDriver();
                        break;

                    default:
                        log.error("Invalid browser name provided: {}", br);
                        return;
                }

            } catch (Exception e) {
                log.error("Local WebDriver initialization failed", e);
                throw e;
            }
        }

        // ============================
        // COMMON DRIVER SETUP
        // ============================
        driver.set(localDriver);
        log.debug("WebDriver instance assigned to ThreadLocal.");

        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        log.debug("Implicit wait set to 10 seconds.");

        String url = p.getProperty("appURL");
        log.info("Navigating to URL: {}", url);

        getDriver().get(url);
        getDriver().manage().window().maximize();
        log.info("Browser window maximized.");
    }

    @AfterClass(groups = {"sanity","regression","datadriven"})
    public void closeApp() {
        try {
            log.info("Closing the browser.");
            getDriver().quit();
            log.info("Browser closed successfully.");
        } catch (Exception e) {
            log.error("Error occurred while closing the browser.", e);
        }
    }

    public String captureScreen(String tname) throws IOException {

        log.info("Capturing screenshot for test: {}", tname);

        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";

        try {
            File sourceFile = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);
            File targetFile = new File(targetFilePath);

            Files.copy(sourceFile.toPath(), targetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

            log.info("Screenshot saved at: {}", targetFilePath);
        } catch (Exception e) {
            log.error("Failed to capture screenshot for: {}", tname, e);
        }

        return targetFilePath;
    }
}