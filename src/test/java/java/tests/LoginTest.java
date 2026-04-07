package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.CheckoutPage;
import utils.ExtentTestManager;

public class LoginTest extends BaseTest {
	
	    @Test	 	    
	    public void loginWithStandardUser() {

	    	ExtentTestManager.getTest().info("Starting Login Test");
	    	
	        LoginPage loginPage = new LoginPage();
	        CheckoutPage productsPage = loginPage
	                .swipeAndSelectUser()
	                .tapLogin()
	                
	                .tapOnAddToCartButton()
	                .tapOnCartIcon()
	                .tapOnCheckoutButton()
	                
	                
	                .fillFirstName()
	                .fillLastName()
	                .fillZipcode()
	                .tapOnContinueButton()
	                
	                .tapOnFinishButton()
	                .tapOnBackToHomeButton(); 
	        
	        
	        if (productsPage.isOrderConfirmationMessageDisplayed()) {
	        	ExtentTestManager.getTest().pass("Placed an order successfully !! ");
	        } else {
	            ExtentTestManager.getTest().fail("Order was unsuccessful. Please try after sometime !!");
	        }  	        
	    }	    
}