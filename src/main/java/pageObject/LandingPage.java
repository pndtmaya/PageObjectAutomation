package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage 
{
	WebDriver driver;

	public LandingPage(WebDriver driver) 
	{
		this.driver=driver;
		  PageFactory.initElements(driver, this);
		}
	//WebElement email=driver.findElement(By.id("userEmail"));//.sendKeys("maya123@gmail.com");
	
	@FindBy(id="userEmail")
	WebElement Email;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       
	@FindBy(id="userPassword")
	WebElement Password;
	
	@FindBy(id="login")
	WebElement submit;
	
	public ProductCatalog loginApplicaion(String email,String password)
	{
		Email.sendKeys(email);
		Password.sendKeys(password);
		submit.click();		
		ProductCatalog productcatalog=new ProductCatalog(driver);
		return productcatalog;
	}
	
	public void url()
	{
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}
	

}
