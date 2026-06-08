package rahulShettyAcademy;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;




public class Orders extends Abstract {
	 public WebDriver driver;
	 //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
	public Orders(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath = "//tr/td[2]")
	List<WebElement> products;
			  
	public boolean ordersDisplay ( String productName)
	{
		boolean match =true;
		for (WebElement product : products)
		{
		     String actualProductName = product.getText();

		     if (actualProductName.trim().equalsIgnoreCase(productName))
		    {
		        match = true;
		        break;
		    }
		}
		  
		 return match;
	}
	
	
	
	 

}
