package pages;

import org.openqa.selenium.By;

import base.BasePage;
import io.appium.java_client.AppiumBy;

public class CartPage  extends BasePage {
	
	private By checkOutButton = AppiumBy.androidUIAutomator(
    		"new UiSelector().text(\"CHECKOUT\")");
    
    public CheckoutPage tapOnCheckoutButton() {
        click(checkOutButton);
        return new CheckoutPage();
    }
}
