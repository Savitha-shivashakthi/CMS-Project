package objectRepositoryPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage1 {

	//declaration
	@FindBy(name = "user_name")
	private WebElement UNbx;
	
	@FindBy(name = "user_password")
	private WebElement PWDbx;
	
	@FindBy(id = "submitButton")
	private WebElement lgbtn;

	
	//initialization
	
	public LoginPage1(WebDriver d) {
		PageFactory.initElements(d, this);
	}
	
	
	//utilization
	public WebElement getUNbx() {
		return UNbx;
	}

	public WebElement getPWDbx() {
		return PWDbx;
	}

	public WebElement getLgbtn() {
		return lgbtn;
	}
	

}
