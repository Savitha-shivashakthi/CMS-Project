package com.crm.ClientManagementSystem;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import objectRepositoryPOM.HomePage;
import objectRepositoryPOM.LoginPage1;

public class BaseClass1 {
	public static WebDriver d;
	
	Fileutils1 fu=new Fileutils1(); //if we write this inside method we can use this for other methods so if we make globally then we use it for all methods
	SeleniumUtility s=new SeleniumUtility();
	
	@BeforeSuite
	public void connectToDatabase() {
		Reporter.log("Database is connected successfully",true);
	}	
	
	@BeforeTest
	public void launchBrowserAndNavigateToActitime() throws IOException {
		
		d=new ChromeDriver();
		s.maximize(d);
		
		String URL = fu.readCommonData("url");
		s.navToApp(d, URL);
		
	}
	
	@BeforeMethod
	public void loginToCMS() throws IOException {
		String UN = fu.readCommonData("username");
		LoginPage1 l=new LoginPage1(d);
		l.getUNbx().sendKeys(UN);
		
		String PWD = fu.readCommonData("password");
		l.getPWDbx().sendKeys(PWD);
		
		l.getLgbtn().click();
	}
	
	@AfterMethod
	public void logoutfromCMS() {
		HomePage h=new HomePage(d);
		WebElement PF = h.getProfile();
		s.mouseover(d, PF);
		h.getSignout().click();
	}
	
	@AfterTest
	public void closeBrowserOfCMS() {
		s.closeBrowser(d);
	}
}

