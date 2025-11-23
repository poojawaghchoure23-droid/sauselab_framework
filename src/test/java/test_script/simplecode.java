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

public class simplecode extends BaseClass {

	@Test(groups = "regression")
	 public void simplecode() throws InterruptedException{
	 Thread.sleep(5000);

    //driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
		 driver.findElement(By.xpath("(//button[text()=\"Add to cart\"])[1]")).click();
	     driver.findElement(By.xpath("(//button[text()=\"Add to cart\"])[2]")).click();
	     driver.findElement(By.xpath("(//button[text()=\"Add to cart\"])[3]")).click();
        // driver.findElement(By.id("react-burger-menu-btn")).click();
	    // driver.findElement(By.linkText("Logout")).click();
	     
	     
	     
	     
	     driver.navigate().to("https://saucelabs.com/");

	     Thread.sleep(2000);
	     String expected_text =  "Build apps users love with AI-driven quality";
	     WebElement main_title = driver.findElement(By.xpath("//h1[text()=\"Build apps users love with AI-driven quality\"]"));
	     String title_text = main_title.getText();
	     System.out.println(title_text);

		
	     SoftAssert soft = new SoftAssert();
	     soft.assertEquals(title_text, expected_text, "Incorrect page");
         driver.navigate().back();
         soft.assertAll();
	     
	}

}
