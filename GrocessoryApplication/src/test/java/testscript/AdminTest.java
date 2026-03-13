package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import mainProject.Base;
import pages.AdminPage;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;
import utilities.RandomDataUtility;
public class AdminTest extends Base{
	HomePage home;
	AdminPage admin;
	@Test(description="user is trying to add new users")
public void verifyWhetheruserisabletoAddNewuser() throws IOException {
		String usernamevalue=ExcelUtility.readStringData(0, 0, "LoginPage");
		String passwordvalue=ExcelUtility.readStringData(0, 1, "LoginPage");
        LoginPage login=new LoginPage(driver);	
        login.enterUsername(usernamevalue).enterPassword(passwordvalue);
        home=login.clickLoginButton();
		
		admin=home.clickAdminMoreinfo();
		RandomDataUtility data=new RandomDataUtility();
		String adminusernamevalue=data.randomUsername();
		String adminpasswordvalue=data.randomPassword();
		
		admin.clickNewoption().enterAdminUsername(adminusernamevalue).enteradminPassword(adminpasswordvalue).selectUserType().clickSaveoption();
		boolean alertdisplay= admin.getmessage();
		Assert.assertTrue(alertdisplay,Constant.ERRORINADDNEWUSERS);
		
		
	}
	@Test(description="user is trying to search newly added users")
	public void verifyWhetheruserisabletofindaddeduser() throws IOException {
		String usernamevalue=ExcelUtility.readStringData(0, 0, "LoginPage");
		String passwordvalue=ExcelUtility.readStringData(0, 1, "LoginPage");
        LoginPage login=new LoginPage(driver);		
		login.enterUsername(usernamevalue).enterPassword(passwordvalue);
		home=login.clickLoginButton();
		
		admin=home.clickAdminMoreinfo();
		String adminusernamevalue=ExcelUtility.readStringData(0, 0, "AdminPage");
		
		admin.clickSearchOption().entersearchname(adminusernamevalue).selectsearchUserType().SearchOption();
		boolean tabledata=admin.getdata();
		Assert.assertTrue(tabledata, Constant.SEARCHERROR);
}
}
	
	
