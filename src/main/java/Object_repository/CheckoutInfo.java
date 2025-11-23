package Object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutInfo {

	
WebDriver driver;
public CheckoutInfo(WebDriver driver)
{
	this.driver =driver;
	PageFactory.initElements(driver,this);
	}
	
@FindBy(id="first-name")
 private WebElement firstnametf;

@FindBy(id="last-name")
private WebElement lastnametf;

@FindBy(id="postal-code")
private WebElement postalcodetf;

@FindBy(id="continue")
private WebElement countinuebtn;

public WebElement getCountinuebtn() {
	return countinuebtn;
}

public WebDriver getDriver() {
	return driver;
}

public WebElement getFirstnametf() {
	return firstnametf;
}

public WebElement getLastnametf() {
	return lastnametf;
}

public WebElement getPostalcodetf() {
	return postalcodetf;
}
}
