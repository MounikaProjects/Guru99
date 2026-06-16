package pageObjects;

import java.time.Duration;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends BasePage {

	
	//calling constructor
	public LoginPage(WebDriver driver)
	 {
		super(driver);
	}
	
	//Locators
	
	@FindBy(xpath="//*[@name='uid']")
	WebElement userid;
	
	@FindBy(xpath="//*[@name='password']")
	WebElement Password;
	
	@FindBy(xpath="//*[@name='btnLogin']")
	WebElement login_button;

	@FindBy(xpath="//marquee[@class='heading3']")
	WebElement success_msg;

	//Actions

	public void username(String name)
	{
		userid.sendKeys(name);
	}
	
	public void password(String pwd) {
		Password.sendKeys(pwd);
	}
	
	public void submit() {
		login_button.click();
	}
	
	public String message()
	{
		try {
		 return (success_msg.getText());
		}
		
		catch(Exception e) {
			return (e.getMessage());
		}	
	}
	public String loginErrormsg() {
		// Alert errormsg = driver.switchTo().alert();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(6));
		
		Alert alert1 = wait.until(ExpectedConditions.alertIsPresent());
		String msg = alert1.getText();
		return msg;
		
		
	}
}