package pageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import abstractComponents.AbstractComponent;

public class ProductCatalog extends AbstractComponent {
	WebDriver driver;

	public ProductCatalog(WebDriver driver) {
		super(driver);

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// List<WebElement> products=driver.findElements(By.cssSelector(".mb-3"));
	@FindBy(css = ".mb-3")
	List<WebElement> products;
	@FindBy(css = ".ng-animating")
	WebElement Spinner;
	
	
	By productBy = By.cssSelector(".mb-3");
	By addTocart = By.xpath("(//*[@class='btn w-10 rounded'])[2]");
	By ToastMessage = By.cssSelector("#toast-container");

	public List<WebElement> getProductList() {
		ELementToBeAppear(productBy);
		return products;
	}
	

	public WebElement getProductByName(String productName) {
		WebElement prod = getProductList().stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(productName))
				.findFirst().orElse(null);
		return prod;
	}

	public void AddProductToCart(String productName){
		WebElement prod = getProductByName(productName);
		prod.findElement(addTocart).click();
		ELementToBeAppear(ToastMessage);
		ELementToBeDissappear(Spinner);

	}

	
}
