package rahulShettyAcademy;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Abstract {
	
	 WebDriver driver;
	 WebDriverWait wait;
	public Abstract(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
	}
	@FindBy(xpath="//button[contains(text(),'Cart')]")
	private WebElement cart;
	//By cart =By.xpath("//button[contains(text(),'Cart')]");
	//By orders =By.xpath("//button[contains(text(),'ORDERS')]");
	@FindBy(css="button[routerlink='/dashboard/myorders']")
	private WebElement order;
	public CartPage goTocart()
	{
		cart.click();
		CartPage cartpage =new  CartPage(driver);
		return cartpage;
	}
	
	public Orders  goToOrderPage()
	{
		Tobeclible(order);
		order.click();
		Orders order =new Orders (driver);
		return order;
	}

	public void WaitForElementToAppear(By findBy)
	{
	

		    // wait until products appear
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	public void WaitForElementToDispear(WebElement ele)
	{
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		    // wait until products appear
		    wait.until(ExpectedConditions.invisibilityOf(ele));
	}

	public void WaitForELementTobeclible( By  findBy)
	{
		 

		  wait.until(ExpectedConditions.elementToBeClickable(findBy));
       
	}
	public void Tobeclible( WebElement  order2)
	{
		 

		  wait.until(ExpectedConditions.elementToBeClickable(order2));
       
	}
	public void clickWithJS(By findBy)
	{
	   

	    WebElement element = wait.until(
	        ExpectedConditions.elementToBeClickable(findBy));

	    ((JavascriptExecutor) driver)
	        .executeScript("arguments[0].click();", element);
	}
	public WebElement visibleEle(By findBy)
	{
	    

	    return wait.until(
	        ExpectedConditions.visibilityOfElementLocated(findBy));
	    
		
	   
	}
	public void scrollAndClick(WebElement element)
	{
		

		    wait.until(ExpectedConditions.visibilityOf(element));

		    JavascriptExecutor js = (JavascriptExecutor) driver;

		    js.executeScript("arguments[0].scrollIntoView(true);", element);

		    wait.until(ExpectedConditions.elementToBeClickable(element));

		    js.executeScript("arguments[0].click();", element);
	}
	public void clickWhenReady(By countryOption)
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(countryOption)).click();
	}
	
	public void clickWhenReadyExtended(By countryOption, long timeoutSeconds)
	{
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
	        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(countryOption));
	        element.click();
	    } catch(Exception e) {
	        // Provide better error message and rethrow
	        throw new RuntimeException("Failed to click element located by: " + countryOption, e);
	    }
	}
	
	public void sendKeysWhenVisible(By findBy, String text)
	{
	   
	    wait.until(ExpectedConditions.visibilityOfElementLocated(findBy))
	        .sendKeys(text);
	}
	public void appear(By FindBy)
	{
		 

		  wait.until(ExpectedConditions.visibilityOfElementLocated(FindBy));
       
	}

	
}
