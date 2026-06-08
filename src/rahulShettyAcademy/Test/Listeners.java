package rahulShettyAcademy.Test;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import Resource.extentReports;

public class Listeners extends BaseTests  implements ITestListener {
	ExtentTest test;
	ExtentReports extent = extentReports.getReportObject();
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();
    @Override
    public void onTestStart(ITestResult result) {
     test =extent.createTest(result.getMethod().getMethodName());
     extentTest.set(test);
    	
    }

    @Override
    public void onTestSuccess(ITestResult result) {
    	test.pass("Test Passed");
    	

    }

    @Override
    public void onTestFailure(ITestResult result) {
    	 // Mark test as failed in report
    	 extentTest.get().fail(result.getThrowable());
    	 try 
    	    {
    	        // Get driver from test class using reflection
    	        driver = (WebDriver) result.getTestClass()
    	                .getRealClass()
    	                .getField("driver")
    	                .get(result.getInstance());

    	    } 
    	    catch (Exception e) 
    	    {
    	        e.printStackTrace();
    	    }
    	String FilePath = null;
    	try {
		     FilePath=getScreenshot(result.getMethod().getMethodName(),driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	try {
			extentTest.get().addScreenCaptureFromPath(FilePath, result.getMethod().getMethodName());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	

    }

    @Override
    public void onTestSkipped(ITestResult result) {

    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
    	test.fail("Test Failed");
    	extent.flush();

    }

    @Override
    public void onStart(ITestContext context) {
    	

    }

    @Override
    public void onFinish(ITestContext context) {
    	test.info("Test finished");
    	extent.flush();

    }
}
