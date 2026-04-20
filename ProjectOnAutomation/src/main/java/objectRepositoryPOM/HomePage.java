package objectRepositoryPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	//declaration
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement profile;
	
	@FindBy(linkText ="Sign Out")
	private WebElement signout;
	
	@FindBy(xpath="//a[text()='Calendar']")
	private WebElement calendarLink;
	
	@FindBy(xpath="//a[text()='Leads']")
	private WebElement leadsLink;
	
	@FindBy(xpath="//a[text()='Organizations']/parent::td[@class='tabUnSelected']")
	private WebElement orgLink;
	
	@FindBy(xpath="//a[text()='Contacts']")
	private WebElement contactLink;
	
	@FindBy(xpath="//a[text()='Opportunities']/parent::td[@class='tabUnSelected']")
	private WebElement oppUnityLink;
	
	@FindBy(xpath="//a[text()='Products']")
	private WebElement productLink;
	
	@FindBy(xpath="//a[text()='Documents']")
	private WebElement DocumentsLink;
	
	@FindBy(xpath="//a[text()='Email']")
	private WebElement EmailLink;
	
	@FindBy(xpath="//a[text()='Trouble Tickets']/parent::td[@class='tabUnSelected']")
	private WebElement TroubleTicketsLink;
	
	@FindBy(xpath="//a[text()='Dashboard']")
	private WebElement DashboardLink;
	
	
	//initialization
	public HomePage(WebDriver d) {
		PageFactory.initElements(d, this);
	}
	
	//utilization

	public WebElement getProfile() {
		return profile;
	}

	public WebElement getSignout() {
		return signout;
	}

	public WebElement getCalendarLink() {
		return calendarLink;
	}

	public WebElement getLeadsLink() {
		return leadsLink;
	}

	public WebElement getOrgLink() {
		return orgLink;
	}

	public WebElement getContactLink() {
		return contactLink;
	}

	public WebElement getOppUnityLink() {
		return oppUnityLink;
	}

	public WebElement getProductLink() {
		return productLink;
	}

	public WebElement getDocumentsLink() {
		return DocumentsLink;
	}

	public WebElement getEmailLink() {
		return EmailLink;
	}

	public WebElement getTroubleTicketsLink() {
		return TroubleTicketsLink;
	}

	public WebElement getDashboardLink() {
		return DashboardLink;
	}
	
	
	
		
	
}
