package testscript;



import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import mainProject.Base;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageNewsPage;
import utilities.ExcelUtility;
public class ManageNewsTest extends Base{
	HomePage home;
	ManageNewsPage manage;
	@Test(description="user is trying to add new news")
	public void verifyWhetheruserisabletoAddNewNews() throws IOException {
			String usernamevalue=ExcelUtility.readStringData(0, 0, "LoginPage");
			String passwordvalue=ExcelUtility.readStringData(0, 1, "LoginPage");
	        LoginPage login=new LoginPage(driver);		
			login.enterUsername(usernamevalue).enterPassword(passwordvalue);
			home=login.clickLoginButton();
			
			manage=home.clickManagenewsmoreinfo();
			ManageNewsPage manage=new ManageNewsPage(driver);
			manage.clickNew();
			String newmessageinput=ExcelUtility.readStringData(1, 0, "ManageNewsPage");
			manage.clickNew().enterNews(newmessageinput).clickSave();
			boolean display= manage.getdisplay();
			Assert.assertTrue(display,Constant.ERRORINADDNEWSES);
	}
	@Test(description="user is trying to search added new news")
	public void verifyWhetheruserisabletoFindAddedNews() throws IOException {
			String usernamevalue=ExcelUtility.readStringData(0, 0, "LoginPage");
			String passwordvalue=ExcelUtility.readStringData(0, 1, "LoginPage");
	        LoginPage login=new LoginPage(driver);		
			login.enterUsername(usernamevalue).enterPassword(passwordvalue);
			home=login.clickLoginButton();
			
			manage=home.clickManagenewsmoreinfo();
			
			manage.clickSearch();
			String newmessageinput=ExcelUtility.readStringData(1, 0, "ManageNewsPage");
			manage.clickSearch().searchNews(newmessageinput).click();
			boolean correctnews= manage.getTextdisplay();
			Assert.assertTrue(correctnews,Constant.SEARCHNEWSERROR);
	}
}
