package rahulShettyAcademy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;


public class Downloadreport extends Abstract {
	WebDriver driver;
	public Downloadreport(WebDriver driver)
	{  super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	 
	
	public void download()
	{
		 By downloadz = By.cssSelector(".btn.btn-primary.mt-3");
		 /*
		    wait.until(ExpectedConditions.visibilityOfElementLocated( downloadz)).click();*/
		    //By signOut = By.cssSelector(".fa.fa-sign-out");
		    /* wait.until(ExpectedConditions.elementToBeClickable(  signOut)).click(); */
		 appear(downloadz);
		    //clickWithJS(signOut); 
		    
		
	}

}
