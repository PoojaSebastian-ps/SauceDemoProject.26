package com.utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

//import com.baseclass.BaseClass;

import pomPackage.ProductsPage;



public class WebDriverUtilityClass 
{
	
	
	//maximize the window
	public void maximize(WebDriver driver) 
	{
		driver.manage().window().maximize();
		
	}

	//implicit wait
	public void implicitWait(WebDriver driver) 
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
    
	public void explicitltwait(WebDriver driver, WebElement ele) {
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
	}

  
    
	public void switchToFrame(WebDriver driver, int index) {
	
	driver.switchTo().frame(index);
   }
  
    public void switchToFrameWithName(WebDriver driver, String name) {
       driver.switchTo().frame(name);
   }
  
    public void switchToFrameWithReference(WebDriver driver, WebElement element) {
       driver.switchTo().frame(element);
    }

   
    public void select(WebElement element, int index) {
	Select s=new Select(element);
	s.selectByIndex(index);
	
    }
	
	
	
	public void alertAccept(WebDriver driver) 
	{
		driver.switchTo().alert().accept();
	}
	
	public void alertDissmiss(WebDriver driver)
	{
		driver.switchTo().alert().dismiss();
	}
	
	public void closeDriver(WebDriver driver)
	{
		driver.quit();
	}
	
	public void sortProductsByVisibleText(WebDriver driver, ProductsPage p) throws InterruptedException
	{
		
		Select s=new Select(p.getDropdown());
		s.selectByVisibleText("Name (A to Z)");
		Thread.sleep(2000);
		
	}
}
