package base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;

public class BasePage 
{	
	    public AppiumDriver driver;
	    public WebDriverWait wait;

	    public BasePage() {
	        driver = DriverManager.getDriver();
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }

	    protected void click(By locator) {
	        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	    }
	    
	    protected void sendKeys(By locator, String text) {
	        wait.until(ExpectedConditions.elementToBeClickable(locator)).sendKeys(text);
	    }

	    protected boolean isVisible(By locator) {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
	    }
}