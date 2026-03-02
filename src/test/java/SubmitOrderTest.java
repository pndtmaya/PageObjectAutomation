import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.CartPage;
import pageObject.CheckOutPage;
import pageObject.ConfirmationPage;
import pageObject.LandingPage;
import pageObject.ProductCatalog;

public class SubmitOrderTest extends BaseTest {
@Test
public void submitOrder() throws IOException
{
		// TODO Auto-generated method stub
		String ListedProduct="Automation 8";
		
		//LandingPage landingPage=LaunchApplication();	
		//Login into Application
		ProductCatalog productcatalog=landingPage.loginApplicaion("maya123@gmail.com", "IamAngle@000");			
		//Getting the Product List
		List<WebElement>products=productcatalog.getProductList();	
		//Add product to Cart
		productcatalog.AddProductToCart(ListedProduct);	
		//goto cartPage
		CartPage cartPage=productcatalog.goToCartPage();
		//verifying product display
		Boolean match=cartPage.verifyProductdisplay(ListedProduct);
		Assert.assertTrue(match);
		//checkout
		CheckOutPage checkOutPage=cartPage.goToCheckout();
		//selecting the country
		checkOutPage.selectCountry("india");
		//submit order
		ConfirmationPage confirmationPage=checkOutPage.submitOrder();
		String ConfirmMessage=confirmationPage.verifyConfirmationMessage();
			Assert.assertTrue(ConfirmMessage.equalsIgnoreCase("Thankyou for the order."));
	
}


}
