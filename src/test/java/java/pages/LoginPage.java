package pages;

import org.openqa.selenium.By;

import base.BasePage;
import io.appium.java_client.AppiumBy;
import utils.GestureUtils;

public class LoginPage extends BasePage {

	    private By standardUser = AppiumBy.androidUIAutomator(
	            "new UiSelector().text(\"standard_user\")");

	    private By loginButton = AppiumBy.accessibilityId("test-LOGIN");

	    public LoginPage swipeAndSelectUser() {
	        GestureUtils.swipeUp(driver);
	        click(standardUser);
	        return this;
	    }

	    public ProductsPage tapLogin() {
	        click(loginButton);
	        return new ProductsPage();
	    }
}