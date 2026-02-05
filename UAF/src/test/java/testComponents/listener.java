package testComponents;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import resources.htmlReporting;

public class listener extends baseTest implements ITestListener {
	
	ExtentTest test;
	ExtentReports extent = htmlReporting.getReport();
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();
	
	
	public void onTestStart(ITestResult result) {
		test.getExtent().createTest(result.getMethod().getMethodName());
		extentTest.set(test);
		
	}
	
	public void onTestSucess(ITestResult result) {
		extentTest.get().log(Status.PASS, "Passed");
		
	}
	
	public void onTestFailure(ITestResult result) {
		extentTest.get().fail(result.getThrowable());
		
		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		String filePath =null;
		try {
			filePath=takeScreenshot(result.getMethod().getMethodName(),driver);
		}catch(Exception e1) {
			e1.printStackTrace();
		}
		extentTest.get().addScreenCaptureFromPath(filePath,result.getMethod().getMethodName());
	}
	
	public void OnTestFinish(ITestResult result) {
		extent.flush();
		
	}
	
	//onTestStart
	//onTestSucess
	//onTestSKipped
	//onTestFailure
	//onTestFinish



}
