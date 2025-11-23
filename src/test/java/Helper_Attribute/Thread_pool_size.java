package Helper_Attribute;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Thread_pool_size {

	
	WebDriver driver;
    @Test(invocationCount = 5,threadPoolSize = 2)
    public void Amazon() throws InterruptedException
    {
    	driver=new ChromeDriver();
    	driver.get("https://www.instagram.com/accounts/login/");
    	Reporter.log("insta executed",true);
    	Thread.sleep(1000);
    	driver.close();
    	
    }
}
