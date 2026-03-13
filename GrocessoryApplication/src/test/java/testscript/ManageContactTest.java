package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import mainProject.Base;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageContactPage;
import utilities.ExcelUtility;
import utilities.RandomDataUtility;

public class ManageContactTest extends Base {
	HomePage home;
	ManageContactPage manage;
	@Test(description="user is trying to update contact info")
	public void verifyWhetheruserisabletoupdateContactInfo() throws IOException {
			String usernamevalue=ExcelUtility.readStringData(0, 0, "LoginPage");
			String passwordvalue=ExcelUtility.readStringData(0, 1, "LoginPage");
	        LoginPage login=new LoginPage(driver);		
			login.enterUsername(usernamevalue).enterPassword(passwordvalue);
			home=login.clickLoginButton();
			
			manage=home.clickmanagecontactinfo();
		
			
			
			
		String mailidvalue=ExcelUtility.readStringData(2, 1, "ManageContactPage");
		RandomDataUtility data=new RandomDataUtility();
		String phonenumbervalue=data.randomMobileNumber();
		manage.clickActionOption().clearPhonenumber().updatephonenumber(phonenumbervalue).clearmailid().updatermailid(mailidvalue).clickUpdateoption();
			boolean alertdisplay=manage.getdisplay();
			Assert.assertTrue(alertdisplay,Constant.UPDATECONTACTERROR);
			
}
}
