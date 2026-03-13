package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import mainProject.Base;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class HomeTest extends Base{
	HomePage home;
	@Test(description="user is trying to logout from homepage")
	public void verifyWhetherUserIsAbleToLogoutfromHomepage() throws IOException {
			String usernamevalue=ExcelUtility.readStringData(0, 0, "LoginPage");
			String passwordvalue=ExcelUtility.readStringData(0, 1, "LoginPage");
	LoginPage login=new LoginPage(driver);		
	login.enterUsername(usernamevalue).enterPassword(passwordvalue);
	home=login.clickLoginButton();
	
	home.clickAdmin();
	login=home.clickLogout();
	String expected="7rmart supermarket";
	String actual=login.getText();
	Assert.assertEquals(actual, expected,Constant.LOGOUTERROR);
	

}
}
