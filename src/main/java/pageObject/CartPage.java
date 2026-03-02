package pageObject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage
{
	WebDriver driver;

	public CartPage(WebDriver driver) 
	{
		this.driver=driver;
		  PageFactory.initElements(driver, this);
		}
	@FindBy(css = ".cartSection h3")
	List<WebElement> cartProducts;

	@FindBy(xpath = "//*[text()='Checkout']")
	WebElement checkout;

	public Boolean verifyProductdisplay(String ListedProduct )
	{
		Boolean match=cartProducts.stream().anyMatch(cartProduct-> cartProduct.getText().equalsIgnoreCase(ListedProduct));	
		return match;
	}
	
	public CheckOutPage goToCheckout()
	{
		checkout.click();
		return new CheckOutPage(driver);
	}
}
