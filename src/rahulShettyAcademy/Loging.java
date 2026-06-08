package rahulShettyAcademy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loging extends Abstract{
	public WebDriver driver;
	
	public ProductPage ProductCatalague;
	

public Loging(WebDriver driver) 
{
	// TODO Auto-generated constructor stub
	super(driver);
	this.driver = driver;
	PageFactory.initElements(driver,this);
}
	

/*WebElement UserEmail = driver.findElement(By.cssSelector("#userEmail"));
WebElement PassWord =driver.findElement(By.cssSelector("#userPassword"));
WebElement login =driver.findElement(By.cssSelector("#login"));*/

By errorMessage = By.cssSelector(".toast-message");
@FindBy(xpath="//input[@type='email']")
private WebElement UserEmail;

@FindBy(css="#userPassword")
private WebElement PassWord;
@FindBy(css= "#login")
WebElement login;


public void GoTo(WebDriver driver)
{
	driver.get("https://rahulshettyacademy.com/client/auth/login");
}
public ProductPage navigate(String email, String password )
{
	UserEmail.sendKeys(email);
	PassWord.sendKeys(password);
	login.click();
	ProductCatalague = new ProductPage(driver);
	return ProductCatalague; 
	
}
public String geterrorMessage()
{
	visibleEle(errorMessage);
	return driver.findElement(errorMessage).getText();
	
}


}
