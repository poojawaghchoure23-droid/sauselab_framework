package Object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	
	
	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(id="add-to-cart-sauce-labs-backpack")
	 private WebElement addtocartlink;
	
	@FindBy(id="react-burger-menu-btn")
	private WebElement openmenu;
	
	@FindBy(xpath = "//a[@class=\"shopping_cart_link\"]")
	private WebElement store;
	
	@FindBy(linkText = "Logout")
	private WebElement logout;
	
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getAddtocartlink() {
		return addtocartlink;
	}

	public WebElement getOpenmenu() {
		return openmenu;
	}

	public WebElement getStore() {
		return store;
	}

	public WebElement getLogout() {
		return logout;
	}
	
	
}
