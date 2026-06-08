package rahulShettyAcademy.Test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;

import rahulShettyAcademy.CartPage;
import rahulShettyAcademy.Downloadreport;
import rahulShettyAcademy.Loging;
import rahulShettyAcademy.Orders;
import rahulShettyAcademy.ProductPage;
import rahulShettyAcademy.UpdatePayment;
import rahulShettyAcademy.baseTest;

public class standAloneTest extends baseTest {
	String productName ="ZARA COAT 3";
	
	@Test(dataProvider = "getData", groups = {"purchase"} )
	 //retryAnalyzer = RETRY.class)
	public void SubmitOrder(String email, String password) throws IOException, InterruptedException
	{
		
		
	//String email ="kmfiston@yahoo.fr";

	//String Password ="rahulshetty1Academy#";

	
	 Loging logings =launchApp();
	 ProductPage ProductCatalague = logings.navigate(email, password);
     //ProductPage ProductCatalague = new ProductPage(driver);
   
    ProductCatalague.getproductList();
    ProductCatalague.Product();
    //ProductCatalague.getproductList();
    
    CartPage cart = new CartPage(driver);
    UpdatePayment payement=cart.purchase(driver);
   // UpdatePayment payement= new UpdatePayment(driver);
    payement.update();
    Downloadreport download = new Downloadreport(driver);
    download.download();
   
     
  }

	 @Test(dependsOnMethods = {"SubmitOrder"})
	 
	    public void orderHistoryTest()
	    {	
		    String name ="kmfiston@yahoo.fr";
			String PassWord ="rahulshetty1Academy#";
	    	ProductPage ProductCatalague = logings.navigate(name, PassWord);
	    	Orders order=ProductCatalague.goToOrderPage();
	    	Assert.assertTrue(order.ordersDisplay(productName));
	    	
	    }
	
	 @DataProvider
	 public Object getData()
	 {
		 return new Object[][] {
			    
			    {"kmfiston@yahoo.fr ","rahulshetty1Academy#"},
			    {"anshika@gmail.com","Iamking@000"},
			    //{"shetty@gmail.com","Iamking@000 "},
			};
			/*
			 @DataProvider(name = "purchaseData")
	    public Object[][] getData() throws Exception {

	        List<HashMap<String, String>> data =
	                JsonReader.getJsonDataToMap(
	                        System.getProperty("user.dir")
	                        + "/src/rahulShettyAcademy/data/PurchaseOrderFile.json"
	                );

	        return new Object[][] {
	                { data.get(0) },
	                { data.get(1) }
	        };
	    }
			
			 */
	 }
	    
	
}