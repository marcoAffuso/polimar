package it.surgillo.driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {
    private final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public WebDriver createDriver() {
        WebDriver currentDriver = driver.get();
        if (currentDriver != null) {
            return currentDriver;
        }

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("--disable-notifications");

        driver.set(new ChromeDriver(options));
        return driver.get();
    }

    public void destroyDriver() {
        WebDriver currentDriver = driver.get();
        if (currentDriver != null) {
            currentDriver.quit();
            driver.remove();
        }
    }
}
