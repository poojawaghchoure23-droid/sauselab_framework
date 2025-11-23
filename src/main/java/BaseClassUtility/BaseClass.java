package BaseClassUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import Object_repository.HomePage;
import Object_repository.LoginPage;
import utilities.PropertyFileUtility;

public class BaseClass {
	
	  public  WebDriver driver;
	  public PropertyFileUtility putil = new PropertyFileUtility();

	@BeforeSuite(groups = {"smoke","regression"})
	public void configBS()
	{
		Reporter.log("database connectivity",true);
	}

	@BeforeTest(groups = {"smoke","regression"})
	public void configBT()
	{
		Reporter.log("precondition",true);
	}
	
	//@Parameters("Browser")  //cbt
	@BeforeClass(groups = {"smoke","regression"})
	public void configBC() throws IOException
	{
		PropertyFileUtility putil = new PropertyFileUtility();
		String URL = putil.getDataFromPropertyFile("url");
		
//		String BROWSER =brow; //CBT
//		if(BROWSER.equalsIgnoreCase("chrome")) {
//		driver=new ChromeDriver();
//		}
//		if(BROWSER.equalsIgnoreCase("edge")) {
//			driver=new EdgeDriver();
//			}
//		if(BROWSER.equalsIgnoreCase("firefox")) {
//			driver=new EdgeDriver();
//			}
//		
//		else {
//			driver= new ChromeDriver();
//
//		}
//		
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get(URL);
        Reporter.log("Browser configuration done",true);
//		 
        
	}
	@BeforeMethod(groups = {"smoke","regression"})
	public void configBm() throws IOException
	{
		String USER = putil.getDataFromPropertyFile("username");
	    String PASSWORD = putil.getDataFromPropertyFile("password");
	    LoginPage lp= new LoginPage(driver);
	   lp.getUsernametf().sendKeys(USER);
	   lp.getPasswordtf().sendKeys(PASSWORD);
	   lp.getLoginbutton().click();
	   Reporter.log("Logged in",true);
		
	}
	@AfterMethod(groups = {"smoke","regression"})
	public void configAM()
	{
	HomePage hp = new HomePage(driver);
	hp.getOpenmenu().click();
	hp.getLogout().click();
	}
	
	@AfterClass(groups = {"smoke","regression"})
	public void configAC()
	{
		driver.close();
        Reporter.log("browser close",true);
		
	}
	
	@AfterTest(groups = {"smoke","regression"})
	public void configAT()
	
	{
		Reporter.log(" post condition",true);

	}
	
	@AfterSuite(groups = {"smoke","regression"})
	public void configAS()
	{
		Reporter.log("disconnect database",true);

	}
	
}
