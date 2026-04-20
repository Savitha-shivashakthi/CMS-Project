package com.crm.ClientManagementSystem;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class SeleniumUtility {
	
	public void maximize(WebDriver d) {
		d.manage().window().maximize();
		}
	
	public void implicitwait(WebDriver d) {
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public void navToApp(WebDriver d, String url) {
		d.get(url);	
	}
	
	public void mouseover(WebDriver d,WebElement address) {
		Actions a=new Actions(d);
		a.moveToElement(address).perform();
	}
	
	public void closeBrowser(WebDriver d) {
		d.quit();	
	}

	public void handleDropDown(WebElement address, String text) {
		Select s=new Select(address);
		s.selectByContainsVisibleText(text);
	}

}
