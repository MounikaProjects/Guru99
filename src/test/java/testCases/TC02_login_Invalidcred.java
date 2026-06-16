package testCases;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC02_login_Invalidcred extends BaseClass{

@Test
public void Invalidlogin() {
		
//		try {
		
		log.info("<---- App URL is launched ---->");
		LoginPage lp = new LoginPage(driver);
		lp.username(prop.getProperty("validid"));
		lp.password(prop.getProperty("validpw"));
		lp.submit();
		//log.info("<---- confimed the login creds ---->");
		
		//boolean status = lp.message().contentEquals("Welcome To Manager's Page of Guru99 Bank");
			log.error("login is failed"); 
			String alertmsg = lp.loginErrormsg();
			log.debug("Expected result is {} but actual is \"{}\"","\"Welcome To Manager's Page of Guru99 Bank\"", alertmsg);
//	}
//		catch(Exception e) {
//			e.printStackTrace();
//			Assert.fail("Test failed" + e.getMessage());
//		}
		}
}


