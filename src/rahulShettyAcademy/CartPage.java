package rahulShettyAcademy;



import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;




public class CartPage extends Abstract {
	 public WebDriver driver;
	 //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	//WebElement cart = driver.findElement(By.xpath("//button[contains(text(),'Cart')]
			By cart =By.xpath("//button[contains(text(),'Cart')]");
			By checkoutBtn = By.xpath("//button[contains(.,'Checkout')]");
			By spinners =By.cssSelector(".ng-animating");
			  
	public UpdatePayment purchase(WebDriver driver)
	{
		
		 
		   clickWithJS(cart);
		  
		   WebElement checkout = visibleEle(checkoutBtn);
		   
		 
		   scrollAndClick(checkout);
		   //clickWithJS(checkoutBtn);
		   UpdatePayment payement= new UpdatePayment(driver);
		   return payement;
	}
	
	
	
	 

}
