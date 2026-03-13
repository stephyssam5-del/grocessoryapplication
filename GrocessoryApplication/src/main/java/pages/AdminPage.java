package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utilities.PageUtility;

public class AdminPage {
	public WebDriver driver;//instance variable
	PageUtility page=new PageUtility();
	public AdminPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath="//a[contains(@href,'javascript:void(0)')and contains(@class,'btn-danger')]") private WebElement newoption;
	@FindBy(id="username") private WebElement adminusername;
	@FindBy(id="password") private WebElement adminpassword;
	@FindBy(id="user_type") private WebElement usertype;
	@FindBy(name="Create") private WebElement saveoption;
	@FindBy(xpath = "//a[@onclick='click_button(2)']") private WebElement searchoption;
	@FindBy(id="un") private WebElement searchusername;
	@FindBy(id="ut") private WebElement searchusertype;
	@FindBy(name="Search") private WebElement clicksearch;
	@FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']") private WebElement alert;
	@FindBy(xpath = "//table[@class=\"table table-bordered table-hover table-sm\"]")private WebElement tabledata;
	
	
	public AdminPage clickNewoption() {
		newoption.click();
		return this;
	}
	public AdminPage enterAdminUsername(String adminusernamevalue) {
		adminusername.sendKeys(adminusernamevalue);
		return this;
	}
	public AdminPage enteradminPassword(String adminpasswordvalue) {
		adminpassword.sendKeys(adminpasswordvalue);
		return this;
	}
	public AdminPage selectUserType() {
		page.selectDragDropWithValue(usertype, "admin");
		return this;
		
	}
	public AdminPage clickSaveoption() {
		saveoption.click(); 
		return this;
	}
	public boolean getmessage() {
		return alert.isDisplayed();
	}
	
	public AdminPage clickSearchOption() {
		searchoption.click();
		return this;
	}
	public AdminPage entersearchname(String adminusernamevalue) {
		searchusername.sendKeys(adminusernamevalue);
		return this;
	}
	public AdminPage  selectsearchUserType() {
		page.selectDragDropWithValue(searchusertype, "admin");
		return this;
		
	}
	public AdminPage SearchOption() {
		clicksearch.click();
return this;
	}
	public boolean getdata() {
		return tabledata.isDisplayed();
	}
}