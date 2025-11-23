package test_script;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import BaseClassUtility.BaseClass;

public class multiple_products extends BaseClass {

		@Test(groups = "regression")
		 public void multiple_productsTest() throws InterruptedException, IOException {
		 Thread.sleep(5000);

	     //driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
           
	     driver.findElement(By.xpath("(//button[text()=\"Add to cart\"])[1]")).click();
	     driver.findElement(By.xpath("(//button[text()=\"Add to cart\"])[2]")).click();
	     driver.findElement(By.xpath("(//button[text()=\"Add to cart\"])[3]")).click();

	     driver.findElement(By.xpath("//a[@class=\"shopping_cart_link\"]")).click();
	     driver.findElement(By.id("checkout")).click();
	     
	     driver.findElement(By.id("first-name")).sendKeys("pooja");
	     driver.findElement(By.id("last-name")).sendKeys("waghchoure");
	     driver.findElement(By.id("postal-code")).sendKeys("1234567");
	     driver.findElement(By.id("continue")).click();
	     driver.findElement(By.id("finish")).click();
		 Thread.sleep(5000);

		 WebElement img = driver.findElement(By.id("checkout_complete_container"));
 
		File temp = img.getScreenshotAs(OutputType.FILE);

	     File perm = new File("./screenshotss/image1.png");
	     FileHandler.copy(temp, perm);
         driver.navigate().to("https://saucelabs.com/");

	     Thread.sleep(2000);
	     String expected_text =  "Build apps users love with AI-driven quality";
	     WebElement main_title = driver.findElement(By.xpath("//h1[text()=\"Build apps users love with AI-driven quality\"]"));
	     String title_text = main_title.getText();
	     System.out.println(title_text);
	     
	     //verification
//	     if(title_text.contains(expected_text)) {
//		     System.out.println("About us page navigated");
//	     } else
//		System.out.println("we are not in correct page");

	     //hard Assert
	     
	     //Assert.assertEquals(title_text,expected_text ,"incorrect page");
	     
	     
	     //soft assertion implementation
	     SoftAssert soft = new SoftAssert();
	     soft.assertEquals(title_text, expected_text, "Incorrect page");
         driver.navigate().back();
         soft.assertAll();
	     
	     }

     

	     
	     
         
		}
	


