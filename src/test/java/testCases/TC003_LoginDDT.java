package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass   {
	@Test (dataProvider="LoginData", dataProviderClass=DataProviders.class, groups="Datadriven")
	public void verify_loginDDT(String email, String pwd, String exp)
	{
		
		logger.info("********Starting login TC003 LoginDDT***********");
		try
		{
		HomePage hp=new HomePage(driver);
		   hp.clickMyAccount();
		   hp.clickLogin();
		   
		   LoginPage lp =new LoginPage(driver);
		   lp.setEmail(email);
		   lp.setPassword(pwd);
		   lp.clickLogin();
		   
		   
		   MyAccountPage macc=new MyAccountPage(driver);
		   boolean targetpage=macc.isMyAccountPageExit();
		   
		   if(exp.equalsIgnoreCase("valid"))
		   {
			   if(targetpage==true)
			   {
				   macc.clickLogut();
				   Assert.assertTrue(true);
			   }
			   else
			   {
				   Assert.assertTrue(false);
			   }
		   }
		   if(exp.equalsIgnoreCase("invalid"))
		   {
			   if(targetpage==true)
			   {
				   macc.clickLogut();
				   Assert.assertTrue(false);
			   }
			   else
			   {
				   Assert.assertTrue(true);
			   }
		   }
		}
		   catch(Exception e)
		   {
			   Assert.fail();
		   }
		   logger.info("********Finished login TC003 LoginDDT***********");   
	}

}
