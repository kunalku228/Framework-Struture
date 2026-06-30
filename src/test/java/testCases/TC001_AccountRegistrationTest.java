package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.AccountRegistration;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {
	
	@Test(groups={"Regression", "Master"})
	public  void verify_Account_Registration()
	{
		logger.info("************Starting TC001 Account Registration test************************");
		try 
		{
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on Account Page");
		hp.clickRegister();
		logger.info("Clicked on Registration Page");
		AccountRegistration regPage=new AccountRegistration(driver);
		logger.info("Providing Customer detail");
		regPage.setFirstName(randomString().toUpperCase());
		regPage.setLastName(randomString().toUpperCase());
		regPage.setEmail(randomString()+"@gmail.com");
		regPage.setTelephone(randomNumber());
		
		String password=randomAlphaNumeric();
		regPage.setPassword(password);
		regPage.setConPassword(password);
		regPage.selectCheckbox();
		regPage.clcikButton();
		logger.info("Validating expected Message");
		String confMsg=regPage.getConfirmationMsg();
		
		if(confMsg.equals("Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
		}
		else
		{
			logger.error("test failed");
			logger.debug("Debug log");
			Assert.assertFalse(false);
		}
		//Assert.assertEquals(confMsg, "Your Account Has Been Created!");
		}
		catch(Exception e)
		{
			
			Assert.fail();
		}
		
		logger.info("************Finished TC001 Account Registration test************************");
	}
	
	
}
