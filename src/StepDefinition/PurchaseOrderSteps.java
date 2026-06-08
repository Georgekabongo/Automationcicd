package StepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import rahulShettyAcademy.CartPage;
import rahulShettyAcademy.Loging;
import rahulShettyAcademy.Orders;
import rahulShettyAcademy.ProductPage;
import rahulShettyAcademy.UpdatePayment;
import rahulShettyAcademy.baseTest;
import io.cucumber.java.en.Then;
import org.testng.Assert;

/**
 * Step Definition class for Purchase Order feature file
 * This class implements the Gherkin steps defined in PurchaseOrder.feature
 * Extends baseTest to inherit WebDriver initialization and browser management
 */
public class PurchaseOrderSteps extends baseTest{

    private CartPage cartPage;
    private ProductPage productPage;
    private Orders ordersPage;
    private UpdatePayment updatePayment;
    private Loging loging;
    private String productSelected;
    private String confirmationMessage;

    /**
     * Background step: User lands on Ecommerce Page
     * Initializes the driver and navigates to the application
     */
    @Given("I landed on Ecommerce Page")
    public void i_landed_on_ecommerce_page() throws Exception {
        // Initialize the driver using baseTest's IntializeDriver method
        driver = IntializeDriver();
        // Navigate to the login page
        loging = new Loging(driver);
        loging.GoTo(driver);
        System.out.println("User landed on Ecommerce Page");
    }

    /**
     * Given step: User logs in with provided credentials
     * 
     * @param name - Email address of the user
     * @param password - Password for the user account
     */
    @Given("Logged in with username {string} and password {string}")
    public void logged_in_with_username_and_password(String name, String password) {
        // Navigate with the provided credentials using the navigate method
        productPage = loging.navigate(name, password);
        System.out.println("User logged in with email: " + name);
    }

    /**
     * When step: User adds a specific product to the cart
     * 
     * @param productName - Name of the product to add to cart
     */
    @When("I add product {string} to cart")
    public void i_add_product_to_cart(String productName) {
        // Get the product list and add products that match the criteria
        productPage.getproductList();
        productSelected = productName;
        // Use the existing Product method which handles adding items to cart
        productPage.Product();
        System.out.println("Product added to cart: " + productName);
    }

    /**
     * When step: User proceeds to checkout and submits the order
     * 
     * @param productName - Name of the product being checked out
     */
    @When("Checkout {string} and submit the order")
    public void checkout_and_submit_the_order(String productName) {
        cartPage = new CartPage(driver);
        
        // Use the purchase method from CartPage which handles cart and checkout
        updatePayment = cartPage.purchase(driver);
        
        System.out.println("Order submitted for product: " + productName);
    }

    /**
     * Then step: Verify the confirmation message is displayed
     * 
     * @param expectedMessage - The expected confirmation message
     */
    @Then("{string} message is displayed on confirmationPage")
    public void message_is_displayed_on_confirmation_page(String expectedMessage) throws InterruptedException {
        // Call the update method which handles payment and order placement
        updatePayment.update();
        
        // Wait for confirmation page to load
        Thread.sleep(2000);
        
        // Get the confirmation message from the page
        confirmationMessage = driver.findElement(org.openqa.selenium.By.xpath("//h2[@class='hero-primary']")).getText();
        
        // Verify the confirmation message
        Boolean messageMatch = confirmationMessage.trim().equalsIgnoreCase(expectedMessage.trim());
        Assert.assertTrue(messageMatch, 
            "Expected message: '" + expectedMessage + "' but got: '" + confirmationMessage + "'");
        
        System.out.println("Confirmation message verified: " + confirmationMessage);
    }
}
