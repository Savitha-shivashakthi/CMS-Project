package objectRepositoryPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPage {

	//declaration
	@FindBy(xpath ="//img[@title='Create Organization...']")
	private WebElement plusIcon;
	
	@FindBy(name ="accountname")
	private WebElement orgName;
	
	@FindBy(id ="email1")
	private WebElement email;
	
	@FindBy(name="industry")
	private WebElement industryDrop;
	
	@FindBy(name="accounttype")
	private WebElement typedrop;
	
	@FindBy(xpath = "//input[@value='T']")
	private WebElement assignRadioBtn;
	
	@FindBy(name="bill_street")
	private WebElement billaddress;
	
	@FindBy(name="ship_street")
	private WebElement shipaddress;
	
	@FindBy(name="bill_city")
	private WebElement billcity;
	
	@FindBy(name="ship_city")
	private WebElement shipcity;
	
	@FindBy(id ="bill_state")
	private WebElement billstate;
	
	@FindBy(id ="ship_state")
	private WebElement shipstate;
	
	@FindBy(id ="bill_country")
	private WebElement billcountry;
	
	@FindBy(id ="ship_country")
	private WebElement shipcountry;
	
	@FindBy(name="description")
	private WebElement description;
		
	@FindBy(name="button")
	private WebElement savebtn;


	public OrganizationPage(WebDriver d) {
		PageFactory.initElements(d, this);
	}
	
	public WebElement getPlusIcon() {
		return plusIcon;
	}
	
	public WebElement getOrgName() {
		return orgName;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getIndustryDrop() {
		return industryDrop;
	}

	public WebElement getTypedrop() {
		return typedrop;
	}

	public WebElement getAssignRadioBtn() {
		return assignRadioBtn;
	}

	public WebElement getBilladdress() {
		return billaddress;
	}

	public WebElement getShipaddress() {
		return shipaddress;
	}

	public WebElement getBillcity() {
		return billcity;
	}

	public WebElement getShipcity() {
		return shipcity;
	}

	public WebElement getBillstate() {
		return billstate;
	}

	public WebElement getShipstate() {
		return shipstate;
	}

	public WebElement getBillcountry() {
		return billcountry;
	}

	public WebElement getShipcountry() {
		return shipcountry;
	}

	public WebElement getDescription() {
		return description;
	}
	
	public WebElement getsaveBtn() {
		return savebtn;
	}

	
}
