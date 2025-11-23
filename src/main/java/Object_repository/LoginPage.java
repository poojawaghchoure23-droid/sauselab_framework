package Object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="user-name")
	private WebElement usernametf;
	
	@FindBy(id="password")
	private WebElement passwordtf;
	
	@FindBy(xpath="//input[@value=\"Login\"]")
	private WebElement loginbutton;
	
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getUsernametf() {
		return usernametf;
	}

	public WebElement getPasswordtf() {
		return passwordtf;
	}

	public WebElement getLoginbutton() {
		return loginbutton;
	}
	
}
