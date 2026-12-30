package com.saucedemoproject2;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.baseclass.BaseClass;

import pomPackage.CartsPage;
import pomPackage.ProductsPage;

public class RemoveFromCartTest extends BaseClass
{
	
	@Test(groups="smoke")
	public void removeItem() throws InterruptedException {
		
		ProductsPage p=new ProductsPage();
		p.initializeProdPaGEWebElements(driver);
		Thread.sleep(2000);
		p.getAddbackpack().click();
		Thread.sleep(2000);
		p.getCartBtn().click();
		Thread.sleep(2000);
		CartsPage c=new CartsPage();
		c.initializeCartPageItems(driver);
		List<WebElement> itemsInCart=c.getItemsInCart();
		for(WebElement tempItem:itemsInCart) 
		{
			 String actualItem = tempItem.getText();
			if(actualItem.equals("Sauce Labs Backpack")) 
			{
				Thread.sleep(2000);
				c.getRemoveBackPack().click();
			}	
		}
		System.out.println("befoer the last loop");
		for(WebElement updatedTempItems:c.getItemsInCart()) 
		{
			if(updatedTempItems.getText().equals("Sauce Labs Backpack")) 
			{
				Assert.fail();
			}
			
		}
		System.out.println("after the last loop");
		
		
		
		
		
	}

}
