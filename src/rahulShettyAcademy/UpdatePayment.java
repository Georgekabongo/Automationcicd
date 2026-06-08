package rahulShettyAcademy;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.PageFactory;



public class UpdatePayment extends Abstract {
	 public WebDriver driver;
	
	public UpdatePayment(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
   public void update() throws InterruptedException
   {
	    By countryInput = By.xpath("//input[@placeholder='Select Country']");
	    By placeOrder = By.xpath("//a[contains(text(),'Place Order')]");
	    
	    // Send country name to the input field
	    sendKeysWhenVisible(countryInput, "Congo");
	    
	    // Wait for dropdown to appear and select the option
	    Thread.sleep(2000);
	    
	    // Try to find and click the country option with flexible XPath matching
	    selectCountryFromDropdown("Congo");

	    // Click place order
	    clickWhenReady(placeOrder);
	    
   }
   
   private void selectCountryFromDropdown(String countryName) throws InterruptedException
   {
       // Try multiple XPath variations to find the country button
       By[] countryXPaths = {
           By.xpath("//button[contains(@class,'ta-item') and contains(text(),'" + countryName + "')]"),
           By.xpath("//button[contains(@class,'ta-item')][contains(.,'" + countryName + "')]"),
           By.xpath("//span[contains(text(),'" + countryName + "')]/ancestor::button"),
           By.xpath("//div[contains(@class,'ta-item')][contains(.,'" + countryName + "')]")
       };
       
       Exception lastException = null;
       for(By xpath : countryXPaths) {
           try {
               clickWhenReadyExtended(xpath, 15);
               return; // Successfully clicked
           } catch(Exception e) {
               lastException = e;
               // Continue to next XPath variant
           }
       }
       
       // If all XPaths failed, throw the last exception
       if(lastException != null) {
           throw new RuntimeException("Could not find country '" + countryName + "' in dropdown", lastException);
       }
   }
}
