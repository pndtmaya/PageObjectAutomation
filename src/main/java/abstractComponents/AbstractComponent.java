package abstractComponents;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageObject.CartPage;

public class AbstractComponent 
{
	WebDriver driver;

	@FindBy(xpath="(//*[@class='btn btn-custom'])[3]")
	//@FindBy(css="[routerLink*='cart']")
	WebElement cartHeader;
	
	public AbstractComponent(WebDriver driver)
	{
		this.driver=driver;
		 PageFactory.initElements(driver, this);
	}

	public void ELementToBeAppear(By findBy)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
		
	}
	
	public void ELementToBeDissappear(WebElement ele) 
	{
		//Thread.sleep(1000);
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
	wait.until(ExpectedConditions.invisibilityOf(ele));
		
	}
	//	driver.findElement(By.xpath("(//*[@class='btn btn-custom'])[3]")).click();
	public CartPage goToCartPage() 
	{
		cartHeader.click();
		CartPage cartPage=new CartPage(driver);
		return cartPage;
		
	}
}
