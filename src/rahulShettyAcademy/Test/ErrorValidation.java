package rahulShettyAcademy.Test;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import rahulShettyAcademy.Loging;
import rahulShettyAcademy.baseTest;

public class ErrorValidation extends baseTest{
	public Loging logings;
	@Test
	public void SubmitOrder() throws IOException, InterruptedException
	{
		
		
	String name ="kmfiston@yahoo.fr";
	String PassWord ="rahulshetty1Academy#1";
	logings =launchApp();
	logings.navigate(name, PassWord);
	Assert.assertEquals("Incorrect email or password.",logings.geterrorMessage());
	
	
	}
	
	

}
