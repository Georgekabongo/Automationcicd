package rahulShettyAcademy;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class baseTest  {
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
	 //String browserName = pro.getProperty("browser");
	 String browserName =System.getProperty("browser")!=null ? System.getProperty("browser") : pro.getProperty("browser");
	 if (  browserName != null &&  browserName.equalsIgnoreCase("Chrome"))
	 {	 
	    WebDriverManager.chromedriver().setup();
		driver = new  ChromeDriver();
		
	 }	else if (browserName != null && browserName.equalsIgnoreCase("FireFox"))
	 {
		WebDriverManager.firefoxdriver().setup();
		// Ensure Firefox binary is explicitly set if available to avoid session start failures
		FirefoxOptions options = new FirefoxOptions();
		String firefoxPath = "C:\\Program Files\\Mozilla Firefox\\firefox.exe";
		options.setBinary(firefoxPath);
		driver = new FirefoxDriver(options);
		
		 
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
 @BeforeMethod
 public Loging launchApp() throws IOException
 {
	  driver= IntializeDriver();
	  logings = new Loging(driver);
	  logings.GoTo(driver);
	  return logings;
		
 }
 @AfterMethod
 public void close() 
 {
	 driver.close();
		
 }
 
}