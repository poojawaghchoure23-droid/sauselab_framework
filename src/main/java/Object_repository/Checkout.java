package Object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkout {
	
	WebDriver driver;
	
	public Checkout(WebDriver driver)
	{
	 this.driver=driver;
	 PageFactory.initElements( driver,this); 
	}

	@FindBy(xpath = "//button[text()=\"Checkout\"]" )
	WebElement checkout;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getCheckout() {
		return checkout;
	}
	
	
}