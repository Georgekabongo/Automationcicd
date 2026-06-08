package rahulShettyAcademy.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulShettyAcademy.Abstract;
import rahulShettyAcademy.Loging;

public class BaseTests {
	public WebDriver driver;
	 public Loging logings;
	 By signOut = By.cssSelector(".fa.fa-sign-out");
	 public WebDriver IntializeDriver() throws IOException
	 {
		 
		 //System.setProperty("webdriver.chrome.driver","C:\\Users\\Kabongo QA Engineer\\Desktop\\devtools\\chromedriver-win64\\chromedriver.exe");
		 Properties	pro = new Properties();
		 FileInputStream fis = new  FileInputStream( System.getProperty("user.dir")
			        + "\\src\\Resource\\globeData.properties");
		 pro.load(fis);
		 String browserName = pro.getProperty("browser");
		 if (  browserName != null &&  browserName.equalsIgnoreCase("Chrome"))
		 {	 
		    WebDriverManager.chromedriver().setup();
			driver = new  ChromeDriver();
			
		 }	else if (browserName != null && browserName.equalsIgnoreCase("FireFox"))
		 {
			WebDriverManager.firefoxdriver().setup();
			driver = new  FirefoxDriver();
			
			 
		 }
		 else if (browserName != null && browserName.equalsIgnoreCase("IE"))
		 {	
			WebDriverManager.chromedriver().setup();
			driver = new  EdgeDriver();
		
			 
		 }
		 else {

			    throw new RuntimeException("Invalid browser name in properties file");
		 }
		    driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			return driver;
	 }
	 @BeforeMethod(alwaysRun=true)
	 public Loging launchApp() throws IOException
	 {
		  driver= IntializeDriver();
		  logings = new Loging(driver);
		  logings.GoTo(driver);
		  return logings;
			
	 }
	 public  String getScreenshot(String testCaseName, WebDriver driver) throws IOException {

		 TakesScreenshot ts=(TakesScreenshot)driver;
		 File source = ts.getScreenshotAs(OutputType.FILE);
		 File file = new File(System.getProperty("user.dir")+ "//report//" + testCaseName +".png");
		 FileUtils.copyFile(source,file);
		 return System.getProperty("user.dir") +"//reports//"+ testCaseName +".png";
	    }
	 @AfterMethod(alwaysRun=true)
	 public void close() 
	 {
		 driver.close();
			
	 }
		

}
