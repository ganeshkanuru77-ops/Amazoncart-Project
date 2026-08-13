package com.instaProject;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;


public class ListenersPro implements ITestListener {
	static WebDriver driver;
	@Override
	public void onTestSuccess(ITestResult result) {
		
		ITestListener.super.onTestSuccess(result);
		Reporter.log("success");
		
	TakesScreenshot ts = (TakesScreenshot)driver;
	File source =ts.getScreenshotAs(OutputType.FILE);
	File destination= new File("C:\\Automation2\\Passed\\TCPassed"+Math.random()+".png");
	
	}

	@Override
	public void onTestFailure(ITestResult result) {
	
		ITestListener.super.onTestFailure(result);
		Reporter.log("fail");
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source =ts.getScreenshotAs(OutputType.FILE);
		File destination= new File("C:\\Automation2\\Failed\\TCFailed"+Math.random()+".png");
		
	}
	

}
