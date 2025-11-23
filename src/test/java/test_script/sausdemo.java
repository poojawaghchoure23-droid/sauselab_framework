package test_script;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class sausdemo {
	public static void main(String[] args) throws IOException  {
		
		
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
     
     driver.findElement(By.id("user-name")).sendKeys(User);
     driver.findElement(By.id("password")).sendKeys(Pass);

     driver.findElement(By.id("login-button")).click();
     
     driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
     //driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
     driver.findElement(By.id("react-burger-menu-btn")).click();
     driver.findElement(By.linkText("Logout")).click();
	}
}
