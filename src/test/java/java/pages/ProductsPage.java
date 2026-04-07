package pages;

import org.openqa.selenium.By;

import base.BasePage;
import io.appium.java_client.AppiumBy;

public class ProductsPage extends BasePage {

	    private By productsTitle = AppiumBy.androidUIAutomator(
	            "new UiSelector().text(\"PRODUCTS\")");

	    public boolean isProductsPageDisplayed() {
	        return isVisible(productsTitle);
	    }
	    
	    private By selectAProduct = AppiumBy.androidUIAutomator(
	    		"new UiSelector().text(\"ADD TO CART\").instance(0)");
	    
	    private By cartIcon = AppiumBy.androidUIAutomator(
	    		"new UiSelector().className(\"android.widget.ImageView\").instance(3)");
	    
	    public ProductsPage tapOnAddToCartButton() {
	        click(selectAProduct);
	        return this;
	    }
	    
	    public CartPage tapOnCartIcon() {
	        click(cartIcon);
	        return new CartPage();
	    }   
	}