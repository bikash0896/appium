package pages;

import org.openqa.selenium.By;

import base.BasePage;
import io.appium.java_client.AppiumBy;
import utils.ConfigReader;

public class CheckoutPage extends BasePage {
	
	private By firstName = AppiumBy.androidUIAutomator(
    		"new UiSelector().text(\"First Name\")");
	
	private By lastName = AppiumBy.androidUIAutomator(
    		"new UiSelector().text(\"Last Name\")");
	
	private By pinCode = AppiumBy.androidUIAutomator(
    		"new UiSelector().text(\"Zip/Postal Code\")");
	
	private By continueButton = AppiumBy.androidUIAutomator(
    		"new UiSelector().text(\"CONTINUE\")");
	
	private By finishButton = AppiumBy.androidUIAutomator(
    		"new UiSelector().text(\"FINISH\")");
	
	private By confirmationMessage = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"THANK YOU FOR YOU ORDER\")");
	
	private By backToHome = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"BACK HOME\")");

    public CheckoutPage fillFirstName() {
    	sendKeys(firstName,ConfigReader.get("userFirstName"));
        return this;
    }
    
    public CheckoutPage fillLastName() {
    	sendKeys(lastName,ConfigReader.get("userLastName"));
        return this;
    }
    
    public CheckoutPage fillZipcode() {
    	sendKeys(pinCode,ConfigReader.get("userPincode"));
        return this;
    }
    
    public CheckoutPage tapOnContinueButton() {
        click(continueButton);
        return this;
    }
    
    public CheckoutPage tapOnFinishButton() {
        click(finishButton);
        return this;
    }
    
    public boolean isOrderConfirmationMessageDisplayed() {
        return isVisible(confirmationMessage);
    }
    
    public CheckoutPage tapOnBackToHomeButton() {
        click(finishButton);
        return this;
    }    
    
}

