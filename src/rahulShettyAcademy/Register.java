package rahulShettyAcademy;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.Select;

import org.testng.Assert;

public class Register  extends Abstract{
     WebDriver driver;
	
	public Register(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	

	 
	@FindBy(xpath="//a[@class='text-reset']")
	WebElement TextReset;
	@FindBy(xpath="//input[@type='firstName']")
	WebElement Firstname;
	@FindBy(xpath="//input[@id='lastName']")
	WebElement LastName;
	@FindBy(xpath="//input[@type='email']")
	WebElement Email;
	@FindBy(xpath="//input[@placeholder='enter your number']")
	WebElement Number;
	@FindBy(xpath="//input[@type='radio']")
	WebElement radioButton;
	@FindBy(css="#userPassword")
	WebElement Userpassword;
	@FindBy(css="#confirmPassword")
	WebElement ConfirmPassword;
	
	
	@FindBy(xpath="//div/input[@type='checkbox']")
	 WebElement  Check;
	 @FindBy(xpath="//input[@id='login']")
	 WebElement Login;
	 @FindBy(css="//input[@id='login']")
	 WebElement Reset;
	 
	 @FindBy(css="//.custom-select")
	  WebElement statiSelect;
	
	//By placeOrder = By.xpath("//a[contains(text(),'Place Order')]");
	 By clicable =By.cssSelector(".text-reset");
	 By options  =By.cssSelector(".custom-select");
	
	public void register(WebDriver driver )
	{
		 //String firstName ="Fils"; String  lastName ="Kabongo"; String email="kmfiston@yahoo.fr";
		TextReset.click();
		//By Reset=By.xpath("//a[@class='text-reset']");
		Firstname.sendKeys("Fils");
		LastName.sendKeys("Kabongo");
		Email.sendKeys("kmfiston@yahoo.fr");
		Number.sendKeys("1613319091");
		//the explicit wait and i target on the  the select element
		
	    //WebElement statiSelect =driver.findElement(By.cssSelector(".custom-select"));
		visibleEle( options);
		WebElement statiSelect =driver.findElement(By.cssSelector(".custom-select"));
		
		Select selectStat = new Select(statiSelect);
		selectStat.selectByVisibleText("Engineer");
		
		boolean radioselect =driver.findElement(By.xpath("//input[@type='radio']")).isSelected();
		Assert.assertFalse(radioselect);
		radioButton.click();
		Userpassword.sendKeys("rahulshetty1Academy#");
		ConfirmPassword.sendKeys("rahulshetty1Academy#");
		//the assert that i am using here it just for validation of the password
		Assert.assertEquals("rahulshetty1Academy#", "rahulshetty1Academy#");
		Check.click();
		Login.click();
		
		WaitForELementTobeclible( clicable);
	}

}
