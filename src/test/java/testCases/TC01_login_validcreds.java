package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC01_login_validcreds extends BaseClass{

	@Test
	public void login() {
		
		try {
		
		log.info("<---- App URL is launched ---->");
		LoginPage lp = new LoginPage(driver);
		lp.username(prop.getProperty("validid"));
		lp.password(prop.getProperty("validpwd"));
		lp.submit();
		log.info("<---- confimed the login creds ---->");
		boolean status = lp.message().contentEquals("Welcome To Manager's Page of Guru99 Bank");
		if(status==true) {
			System.out.println(lp.message());
			log.info("<---- Logged in successfully ---->");
		}
		else {
			Assert.fail();
		}
	}
		catch(Exception e) {
			e.printStackTrace();
		}
		}
}
