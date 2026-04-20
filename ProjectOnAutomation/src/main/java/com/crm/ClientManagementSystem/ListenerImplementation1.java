package com.crm.ClientManagementSystem;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;


public class ListenerImplementation1 extends BaseClass1 implements ITestListener{
	ExtentReports report;
	
	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log("Testscript Started",true);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String name = result.getName();
		report.createTest(name);
		Reporter.log("Successfully done! ",true);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		
	    String name = result.getName();
	    TakesScreenshot t=(TakesScreenshot)d;
		File src = t.getScreenshotAs(OutputType.FILE);
		File dest=new File("./ScreenShort/"+name+".png");
		try {
			Files.copy(src, dest);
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
	
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
	
	}

	@Override
	public void onStart(ITestContext context) {
		ExtentSparkReporter r=new ExtentSparkReporter("./ExtentReports/Report.html");
		r.config().setDocumentTitle("CMS");
		r.config().setReportName("Execution Details");
		r.config().setTheme(Theme.DARK);
		
		report=new ExtentReports();
		report.attachReporter(r);
		report.setSystemInfo("url", "http://localhost:8888");
		report.setSystemInfo("OS", "Windows");
		report.setSystemInfo("browser", "chrome");
		report.setSystemInfo("test engineer", "Savi");

		
	}

	@Override
	public void onFinish(ITestContext context) {
		report.flush();

	}

}
