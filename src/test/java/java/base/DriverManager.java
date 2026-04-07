package base;

import java.net.URI;
import java.net.URL;

import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import utils.ConfigReader;

public class DriverManager {

    public static AppiumDriver driver;

    public static void initDriver() throws Exception {

    	URL url=URI.create(ConfigReader.get("appiumServerURL")).toURL();
        DesiredCapabilities dc = new DesiredCapabilities();
        dc.setCapability("platformName", ConfigReader.get("platformName"));
        dc.setCapability("platformVersion", ConfigReader.get("platformVersion"));
        dc.setCapability("udid", ConfigReader.get("deviceName"));
        dc.setCapability("automationName", ConfigReader.get("automationName"));
        dc.setCapability("appPackage", ConfigReader.get("appPackage"));
        dc.setCapability("appActivity", ConfigReader.get("appActivity"));
        
        driver = new AndroidDriver(url, dc);
    }

    public static AppiumDriver getDriver() {
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}