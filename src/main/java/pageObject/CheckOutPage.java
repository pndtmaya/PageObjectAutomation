package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponents.AbstractComponent;

public class CheckOutPage extends AbstractComponent

{
	WebDriver driver;

	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		  PageFactory.initElements(driver, this);
		// TODO Auto-generated constructor stub
	}

	
	@FindBy (xpath="//*[@placeholder='Select Country']")
	WebElement country;
	//@FindBy (xpath="///*[text()='Place Order ']")
	//@FindBy(xpath="'//*[@class='btnn action__submit ng-star-inserted']'")
	@FindBy (css=".action__submit")
	WebElement submit;
	@FindBy (xpath="(//button[contains(@class,'ta-item')])[2]")
	WebElement selectCountry;
	
	public void selectCountry(String countryname)
	{
		
		Actions a= new Actions(driver);
		a.sendKeys(country, countryname).build().perform();		
		ELementToBeAppear(By.cssSelector(".ta-results"));
		driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
	}
	public ConfirmationPage submitOrder()
	{
		submit.click();
		return new ConfirmationPage(driver);
	}
	
	
	
}
