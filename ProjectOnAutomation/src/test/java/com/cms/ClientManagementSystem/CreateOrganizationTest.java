package com.cms.ClientManagementSystem;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.ClientManagementSystem.BaseClass1;
import com.crm.ClientManagementSystem.Fileutils1;
import com.crm.ClientManagementSystem.ListenerImplementation1;
import com.crm.ClientManagementSystem.SeleniumUtility;

import objectRepositoryPOM.HomePage;
import objectRepositoryPOM.OrganizationPage;

@Listeners(ListenerImplementation1.class)
public class CreateOrganizationTest extends BaseClass1{

	@Test
	public void create() throws IOException {
		HomePage h=new HomePage(d);
		h.getOrgLink().click();
	    
		OrganizationPage og=new OrganizationPage(d);
		og.getPlusIcon().click();
		
		Fileutils1 f= new Fileutils1();
		String orgname = f.readExcelData("TestingData", 1, 1);
		og.getOrgName().sendKeys(orgname);
		
		String email = f.readExcelData("TestingData", 1, 2);
		og.getEmail().sendKeys(email);
	
		
		WebElement eleADD = og.getIndustryDrop();
		
//		Select s=new Select(eleADD);                      // we removed this and kept in seleniumUtility and calling here
//		s.selectByContainsVisibleText("Engineering");
		
		//or
		SeleniumUtility s=new SeleniumUtility();
		s.handleDropDown(eleADD, "Engineering");
		
		WebElement eleADD1 = og.getTypedrop();
        s.handleDropDown(eleADD1, "Customer");
		
		og.getAssignRadioBtn().click();
		
		String BAddress = f.readExcelData("TestingData", 1, 3);
		og.getBilladdress().sendKeys(BAddress);
		
		String SAddress = f.readExcelData("TestingData", 1, 4);
		og.getShipaddress().sendKeys(SAddress);
		
		String BCity = f.readExcelData("TestingData", 1, 5);
		og.getBillcity().sendKeys(BCity);
		
		String SCity = f.readExcelData("TestingData", 1, 6);
		og.getShipcity().sendKeys(SCity);
		
		String BState = f.readExcelData("TestingData", 1, 7);
		og.getBillstate().sendKeys(BState);
		
		String SState = f.readExcelData("TestingData", 1, 8);
		og.getShipstate().sendKeys(SState);
		
		String BCountry = f.readExcelData("TestingData", 1, 9);
		og.getBillcountry().sendKeys(BCountry);
		
		String SCountry = f.readExcelData("TestingData", 1, 10);
		og.getShipcountry().sendKeys(SCountry);
		
		String Description = f.readExcelData("TestingData", 1, 11);
		og.getShipcountry().sendKeys(Description);
		
//	    og.getsaveBtn().click();
	
	}
}
