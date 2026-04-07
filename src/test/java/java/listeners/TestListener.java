package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.*;

import utils.ExtentManager;
import utils.ExtentTestManager;
import utils.ScreenshotUtils;

	public class TestListener implements ITestListener {

	    ExtentReports extent = ExtentManager.getInstance();

	    @Override
	    public void onTestStart(ITestResult result) {
	        ExtentTest test = extent.createTest(result.getName());
	        ExtentTestManager.setTest(test);
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	        ExtentTestManager.getTest().pass("Test Passed");
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {

	        String screenshot = ScreenshotUtils.captureScreenshot(result.getName());

	        ExtentTestManager.getTest()
	                .fail(result.getThrowable())
	                .addScreenCaptureFromPath(screenshot);
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {
	        ExtentTestManager.getTest().skip("Test Skipped");
	    }

//	    @Override
//	    public void onFinish(ITestResult result) {
//	        extent.flush();
//	    }
	}
