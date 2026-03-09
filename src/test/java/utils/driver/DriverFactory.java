package utils.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import utils.config.ConfigReader;

public class DriverFactory {

    private static ThreadLocal<WebDriver> tldriver = new ThreadLocal<>();

    public static void initDriver(){

        String browser = ConfigReader.getProperty("browser");
        boolean headless = Boolean.parseBoolean(ConfigReader.getProperty("headless"));

        WebDriver driver = null;

        if (browser.equalsIgnoreCase("chrome")){
            ChromeOptions options = new ChromeOptions();
            if (headless){
                options.addArguments("--headless");
                options.addArguments("--disable-gpu");
            }
            driver = new ChromeDriver(options);
        } else if (browser.equalsIgnoreCase("firefox")) {
            FirefoxOptions options = new FirefoxOptions();
            if(headless){
                options.addArguments("--headless");
            }
            driver = new FirefoxDriver(options);
        }
        tldriver.set(driver);
        getDriver().manage().window().maximize();


    }

    public static WebDriver getDriver() {
        return tldriver.get();
    }
    public static void quitDriver(){
        getDriver().quit();
        tldriver.remove();
    }
}
