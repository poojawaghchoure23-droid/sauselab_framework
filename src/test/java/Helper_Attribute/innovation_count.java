package Helper_Attribute;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class innovation_count {

	WebDriver driver;
    @Test(invocationCount = 5)
    public void Amazon()
    {
    	driver=new ChromeDriver();
    	driver.get("https://www.amazon.in/");
    	Reporter.log("amazon executed",true);
    	driver.close();
    	
    }

    @Test(invocationCount = 2)
    public void Flipcart()
    {
    	driver=new ChromeDriver();
    	driver.get("https://www.flipkart.com/");
    	Reporter.log("Flipcart executed",true);
    	driver.close();
    	
    	
    }



}
