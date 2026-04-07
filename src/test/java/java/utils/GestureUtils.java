package utils;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import io.appium.java_client.AppiumDriver;

public class GestureUtils
{	
	    public static void swipeUp(AppiumDriver driver) {

	        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
	        Sequence swipe = new Sequence(finger, 1);

	        swipe.addAction(finger.createPointerMove(Duration.ZERO,
	                PointerInput.Origin.viewport(), 536, 1751));

	        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

	        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500),
	                PointerInput.Origin.viewport(), 527, 1117));

	        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

	        driver.perform(Arrays.asList(swipe));
	    }
	}