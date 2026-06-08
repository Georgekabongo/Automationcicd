package rahulShettyAcademy;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class ProductPage extends Abstract{
	
	WebDriver driver;
	
	public  ProductPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	 //List<WebElement> produList = driver.findElements(By.cssSelector(".col-lg-4")); pagefactory 
	 @FindBy(css=".col-lg-4")
	 List<WebElement> products;
	 
	 @FindBy(css=".ng-animating")
	 WebElement spinner;
	 
	 // wait until products appear
	 // wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".col-lg-4"))); driver.element
	 By ProductsBy=By.cssSelector(".col-lg-4");
	 By product=By.cssSelector("b");
	 By add =By.xpath(".//button[contains(text(),'Add To Cart')]");
	 
	 
	// By spinner = By.cssSelector(".ng-animating");
	public  List<WebElement> getproductList()
	{
		appear(ProductsBy);	
		 return products;
	}
	public  void  Product ()
	{
		
		 for(int i = 0; i < products.size(); i++)
		   {
		        String productName = products.get(i).findElement(By.cssSelector("b")).getText();

		       if(  productName.equalsIgnoreCase("adidas original")
		    		   ||productName.equalsIgnoreCase("iphone 13 pro")||productName.equalsIgnoreCase("ZARA COAT 3"))
		           
		       {
		    	   WebElement addToCartBtn = products.get(i)
		                  .findElement(By.xpath(".//button[contains(text(),'Add To Cart')]"));

		          //wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
		    	   ((JavascriptExecutor) driver).executeScript("arguments[0].click();",   addToCartBtn);
		    	   
		    	  
		       }
		            
		        
		       
		  
		    }
		 
		 
		 WaitForElementToDispear(spinner);
		
		 
	}

}
