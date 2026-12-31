package com.saucedemoproject2;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.baseclass.BaseClass;

import pomPackage.CartsPage;
import pomPackage.ProductsPage;

public class AddToCartTest extends BaseClass
{
	@Test(groups="regression")
	public void addProduct() throws InterruptedException {
		
		ProductsPage p=new ProductsPage();
		p.initializeProdPaGEWebElements(driver);
		Thread.sleep(2000);
		p.getAddbackpack().click();
		Thread.sleep(2000);
		p.getCartBtn().click();
		CartsPage cart=new CartsPage();
		cart.initializeCartPageItems(driver);
		List<WebElement> itemsInCart = cart.getItemsInCart();
	    boolean itemFound = false;
		for(WebElement tempItemsInCart:itemsInCart) {
			if(tempItemsInCart.getText().equals("Sauce Labs Backpack"))
			{
				itemFound=true;
				break;
			}
		
		}
		Assert.assertTrue(itemFound,"product not found in cart");
		Reporter.log("product found in cart",true);
		
		
	}
	//updated code
	

}
