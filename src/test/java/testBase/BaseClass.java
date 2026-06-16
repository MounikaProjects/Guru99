package testBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

	public static WebDriver driver;
	public Properties prop;
	public Logger log;
	
	@BeforeClass
	@Parameters({"browser"})
	public void setup(String br) throws IOException {
		
		//property files(test data)
		prop=new Properties();
		FileInputStream file = new FileInputStream("C:\\Users\\Bhavya sri\\eclipse-workspace\\guru99\\src\\test\\resources\\config.properties");
		prop.load(file);
		
		//log files
		log = LogManager.getLogger(this.getClass());
		switch(br.toLowerCase()){
		case "chrome": driver = new ChromeDriver();
		break;
		
		case "firefox": driver = new FirefoxDriver();
		break;
		
		default: System.out.println("Invalid browser");
		break;
		}
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get(prop.getProperty("appurl"));
		driver.manage().window().maximize();
		
	}
	@AfterClass
	public void teardown()
	{
		driver.quit();
	}
	
	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
				
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		//String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
		String targetFilePath="C:\\Users\\Bhavya sri\\eclipse-workspace\\guru99\\screenshots" + tname + "_" + timeStamp + ".png";
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
			
		return targetFilePath;

	}

}
