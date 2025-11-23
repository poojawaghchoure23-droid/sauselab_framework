package test_script;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Object_repository.Checkout;
import Object_repository.CheckoutInfo;
import Object_repository.HomePage;
import Object_repository.LoginPage;

public class addtocart_checkout {

public static void main(String[] args) throws IOException, InterruptedException  {
		
		
	    FileInputStream fis = new FileInputStream("C:\\Users\\Roshan\\Desktop\\sausedemo.properties");		

	     Properties prop = new Properties();
	     prop.load(fis);
	     String URL = prop.getProperty("url");
	    String User = prop.getProperty("username");
	    String Pass = prop.getProperty("password");
	    
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	     driver.get(URL);
	     
	     
	     LoginPage lp = new LoginPage(driver);
	     lp.getUsernametf().sendKeys(User);
	     lp.getPasswordtf().sendKeys(Pass);
	     lp.getLoginbutton().click();
	     
	     Thread.sleep(2000);
	     HomePage hp = new HomePage(driver);
	     hp.getStore().click();
	    // hp.getLogout().click();
	    
	     Checkout ch=new Checkout(driver);
	     ch.getCheckout().click();
	     Thread.sleep(2000);

	     
	     
	     FileInputStream fis1 = new FileInputStream("C:\\Users\\Roshan\\Documents\\Book1.xlsx");
		 Workbook wb = WorkbookFactory.create(fis1);
		 String firstname = wb.getSheet("sheet1").getRow(0).getCell(1).getStringCellValue();
		 String lastname = wb.getSheet("sheet1").getRow(1).getCell(1).getStringCellValue();
		 String postalcode = wb.getSheet("sheet1").getRow(2).getCell(1).getStringCellValue();
         System.out.println(firstname);

		 wb.close();
		 CheckoutInfo ci = new CheckoutInfo(driver);
		 ci.getFirstnametf().sendKeys(firstname);
		 ci.getLastnametf().sendKeys(lastname);
		 ci.getPostalcodetf().sendKeys(postalcode);
		 ci.getCountinuebtn().click();

}


	
	
	
	
	
	
	
}
