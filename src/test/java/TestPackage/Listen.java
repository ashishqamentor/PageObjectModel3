package TestPackage;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class Listen extends Baseclass implements ITestListener
{
	ExtentReports extent = extentreportObj();
	ExtentTest test ;
	ThreadLocal<ExtentTest> thread = new ThreadLocal<>();

	@Override
	public void onTestStart(ITestResult result) 
	{
		// TODO Auto-generated method stub
		ITestListener.super.onTestStart(result);
		System.out.println("test started");
		String testname =result.getMethod().getMethodName();
		test= extent.createTest(testname);
		thread.set(test);
		thread.get()  .info("ashish doing pageobject model");
				
	}

	@Override
	public void onTestSuccess(ITestResult result) 
	{
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
		thread.get().pass("test is pass successfully");
		
		try {
			
			w = (WebDriver)result.getTestClass().getRealClass().getField("w").get(result.getInstance());
			String testname =result.getMethod().getMethodName();
			File f = screenshot(w,testname);
			String path = f.getAbsolutePath();
			
			thread.get().addScreenCaptureFromPath(path);
		
		} catch (Exception e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		extent.flush();
	}

	@Override
	public void onTestFailure(ITestResult result) 
	{
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
		thread.get().fail("test is failed");
	
		try {
			w = (WebDriver)result.getTestClass().getRealClass().getField("w").get(result.getInstance());
			String testname =result.getMethod().getMethodName();
			File f = screenshot(w,testname);
			String path = f.getAbsolutePath();
			
			thread.get().addScreenCaptureFromPath(path);
		
		
		} catch (Exception e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		extent.flush();
	}

	@Override
	public void onTestSkipped(ITestResult result) 
	{
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
	}

}
