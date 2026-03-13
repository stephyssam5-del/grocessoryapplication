package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import constants.Constant;
import mainProject.Base;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends Base{
	HomePage page;
	@Test(priority=1,description="user is trying to login with valid credentials",groups= {"smoke"})
	public void verifyWhetherUserIsAbleToLoginWithValidCredentials() throws IOException {
			String usernamevalue=ExcelUtility.readStringData(0, 0, "LoginPage");
			String passwordvalue=ExcelUtility.readStringData(0, 1, "LoginPage");
	LoginPage login=new LoginPage(driver);		
	login.enterUsername(usernamevalue).enterPassword(passwordvalue);
	page=login.clickLoginButton();
	boolean dashboardvalue= login.isDashboardDisplayed();
	Assert.assertTrue(dashboardvalue,Constant.VALIDCREDENTIALERROR);
}
	@Test(priority=2,description="user is trying to login with invalid credentials",retryAnalyzer=retry.Retry.class)
	public void verifyWhetherUserIsAbleToLoginWithInValidCredentials() throws IOException {
		String usernamevalue=ExcelUtility.readStringData(1, 0, "LoginPage");
		String passwordvalue=ExcelUtility.readStringData(1, 1, "LoginPage");
		LoginPage login=new LoginPage(driver);		
login.enterUsername(usernamevalue).enterPassword(passwordvalue).clickLoginButton();
String expected="7rmart supermarket";
String actual=login.getText();
Assert.assertEquals(actual, expected,Constant.INVALIDCREDENTIALERROR);
	
}
	@Test(priority=3,description="user is trying to login with valid username and invalid password")
	public void verifyWhetherUserIsAbleToLoginWithValidUsernameAndInvalidPassword() throws IOException {
		String usernamevalue=ExcelUtility.readStringData(2, 0, "LoginPage");
		String passwordvalue=ExcelUtility.readStringData(2, 1, "LoginPage");
		LoginPage login=new LoginPage(driver);			
login.enterUsername(usernamevalue).enterPassword(passwordvalue).clickLoginButton();
String expected="7rmart supermarket";
String actual=login.getText();
Assert.assertEquals(actual, expected,Constant.INVALIDCREDENTIALERROR);
	
}
	@Test(priority=4,groups= {"smoke"},description="user is trying to login with invalid username and valid password",dataProvider="loginProvider")
	public void verifyWhetherUserIsAbleToLoginWithInvalidUsernameAndValidPassword(String usernamevalue,String passwordvalue ) throws IOException {
		//String usernamevalue=ExcelUtility.readStringData(3, 0, "LoginPage");
		//String passwordvalue=ExcelUtility.readStringData(3, 1, "LoginPage");
		LoginPage login=new LoginPage(driver);			
login.enterUsername(usernamevalue).enterPassword(passwordvalue).clickLoginButton();
String expected="7rmart supermarket";
String actual=login.getText();
Assert.assertEquals(actual, expected,Constant.INVALIDCREDENTIALERROR);
	
}
	@DataProvider(name = "loginProvider")
	public Object[][] getDataFromDataProvider() throws IOException {

	return new Object[][] { new Object[] { "admin22", "admin" }, new Object[] { "admin123", "admin" }};
	
	
	}
}
