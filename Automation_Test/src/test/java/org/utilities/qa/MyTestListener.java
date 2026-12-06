package org.utilities.qa;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyTestListener implements ITestListener {
	
	@Override
	public void onStart(ITestContext context) {
		//Initialize the report before suite execution starts
		ExtentManager.initReport();
		
	}
	
	@Override
	public void onTestStart(ITestResult result) {
		// Create a new test node in the report using the method name 
		ExtentManager.createTest(result.getMethod().getMethodName());
		System.out.println("Test started: " + result.getName());
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		ExtentManager.getTest().pass("Test Passed");
		System.out.println("Test passed successfully: " + result.getName());
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		
		ExtentManager.getTest().fail(result.getThrowable());
		System.out.println("Test Failed : " + result.getName());
		
		// Optional : If you use Selenium, you can attach screenshots here: 
		// String screenshotPath = captureScreenshot(result.getName());
		// ExtentManager.getTest().addScreenCaptureFromPath(screenshotPath);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		ExtentManager.getTest().skip("Test Skipped: " + result.getThrowable());
		System.out.println("Test skipped : " + result.getName());
	}
	
	@Override
	public void onFinish(ITestContext context) {
		// Write all logged data out to the physical HTML report file
		ExtentManager.flushReport();
	}
	
	/*
	 * @Override public void onTestStart(ITestResult result) {
	 * System.out.println("Test started : " + result.getName()); }
	 * 
	 * @Override public void onTestSuccess(ITestResult result) {
	 * System.out.printIn("Test passed successfully : " + result.getName()); }
	 * 
	 * @Override public void onTestFailure(ITestResult result) (
	 * System.out.printIn("Test failed! Capturing screenshot for: " + result.getName()); 
	 * 
	 * }
	 */
}

