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

import pageObject.LandingPage;

public class StandAloneTest {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		String ListedProduct="ZARA COAT 3";
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.findElement(By.id("userEmail")).sendKeys("maya123@gmail.com");
		//LandingPage landingPage=new LandingPage(driver);		
		driver.findElement(By.id("userPassword")).sendKeys("IamAngle@000");
		driver.findElement(By.id("login")).click();
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		List<WebElement> products=driver.findElements(By.cssSelector(".mb-3"));
		WebElement prod=products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase("ZARA COAT 3")).findFirst().orElse(null);
		for(WebElement name: products)
		{
			System.out.println(name);
		}
		System.out.println();
		prod.findElement(By.xpath("(//*[@class='btn w-10 rounded'])[2]")).click();
	
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		
	
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		
		driver.findElement(By.xpath("(//*[@class='btn btn-custom'])[3]")).click();
		
	List <WebElement> cartProducts=driver.findElements(By.cssSelector(".cartSection h3"));	
	Boolean match=cartProducts.stream().anyMatch(cartProduct-> cartProduct.getText().equalsIgnoreCase(ListedProduct));
	Assert.assertTrue(match);
	driver.findElement(By.xpath("//*[text()='Checkout']")).click();
	
	Actions a= new Actions(driver);
	a.sendKeys(driver.findElement(By.xpath("//*[@placeholder='Select Country']")), "india").build().perform();
	
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
	driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
	//driver.findElement(By.cssSelector(".action_submit")).click();
	driver.findElement(By.xpath("//*[text()='Place Order ']")).click();
	String ConfirmMessage=driver.findElement(By.className("hero-primary")).getText();
	//Assert.assertEquals(ConfirmMessage, " Thankyou for the order.")
	Assert.assertTrue(ConfirmMessage.equalsIgnoreCase("Thankyou for the order."));
	driver.close();
	}

}
