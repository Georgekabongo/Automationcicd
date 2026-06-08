package rahulShettyAcademy;




import java.io.IOException;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Base extends baseTest {

	
		// TODO Auto-generated method stub
		// System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kabongo QA Engineer\\Desktop\\devtools\\chromedriver-win64\\chromedriver.exe");
			
			@Test
			public void SubmitOrder() throws IOException, InterruptedException
			{
				
				
			String name ="kmfiston@yahoo.fr";
			String PassWord ="rahulshetty1Academy#";
			
			//Register register = new  Register(driver);
			/*register.GoTo(driver);
			register.register(driver);
			Loging logings = new Loging(driver);
			logings.GoTo(driver);*/
			
			 Loging logings =launchApp();
			 ProductPage ProductCatalague = logings.navigate(name, PassWord);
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



}
