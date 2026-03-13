package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	public WebDriver driver;//instance variable
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath = "//a[@data-toggle='dropdown']") private WebElement admin;
	@FindBy(xpath = "//a[@href='https://groceryapp.uniqassosiates.com/admin/logout' and @class='dropdown-item']") private WebElement logout;
	@FindBy(xpath = "//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin' and @class='small-box-footer']") private WebElement adminmoreinfo;
	@FindBy(xpath = "//a[@href='https://groceryapp.uniqassosiates.com/admin/list-contact' and  @class='small-box-footer']") private WebElement managecontactinfo;
	@FindBy(xpath = "//a[@href='https://groceryapp.uniqassosiates.com/admin/list-news'  and  @class='small-box-footer']") private WebElement managenewsmoreinfo;
	public HomePage clickAdmin() {
		admin.click();
		return this;
}
	public AdminPage clickAdminMoreinfo() {
		adminmoreinfo.click();
		return new AdminPage(driver);
	}
public LoginPage clickLogout() {
	logout.click();
	return new LoginPage(driver);

}
public ManageContactPage clickmanagecontactinfo() {
	managecontactinfo.click();
	return new ManageContactPage(driver);
}
public ManageNewsPage clickManagenewsmoreinfo() {
	managenewsmoreinfo.click();
	return new ManageNewsPage(driver);
}
}
