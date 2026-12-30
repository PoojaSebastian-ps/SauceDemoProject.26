package com.saucedemoproject2;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.baseclass.BaseClass;


import pomPackage.ProductsPage;

public class SortProductsTest extends BaseClass
{
	
	@Test(groups="smoke")
	public void sortProducts() throws InterruptedException {
		ProductsPage p=new ProductsPage();
		p.initializeProdPaGEWebElements(driver);
		//List<WebElement> originalProductsList = p.getProductsOfProductPage();
		Thread.sleep(2000);
		web.sortProductsByVisibleText(driver, p);
	   List<WebElement> sortedProductsList = p.getProductsOfProductPage();
	
		for(int i=0;i<sortedProductsList.size()-1;i++) {
			int result = sortedProductsList.get(i).getText().compareTo(sortedProductsList.get(i+1).getText());
			if(result>0) {
				Assert.fail();
			}
		}
		
		
		
	}

}
