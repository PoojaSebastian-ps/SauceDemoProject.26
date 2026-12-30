package com.saucedemoproject2;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.baseclass.BaseClass;

import pomPackage.CartsPage;
import pomPackage.CustomerDetailsPage;
import pomPackage.ProductsPage;

public class CheckOutTest extends BaseClass
{
	@Test(groups="regression")
	public void checkout() throws EncryptedDocumentException, IOException, InterruptedException {
		ProductsPage p=new ProductsPage();
		p.initializeProdPaGEWebElements(driver);
		p.getAddbackpack().click();
		Thread.sleep(2000);
		p.getCartBtn().click();
		Thread.sleep(2000);
		CartsPage cart=new CartsPage();
		cart.initializeCartPageItems(driver);
		cart.getCheckoutBtn().click();
		
		CustomerDetailsPage c=new CustomerDetailsPage();
	    c.intializeCutomerDetails(driver);	
	    
	    String firstname = ex.readFirstnameFromExcel("sheet1", 1, 0);
	    String lastname = ex.readLastnameFromExcel("sheet1",1,1);
	    String postalcode = ex.readPostalCode("sheet1",1,2);
	    
	    c.getFirstname().sendKeys(firstname);
	    Thread.sleep(2000);
	    c.getLastname().sendKeys(lastname);
	    Thread.sleep(2000);
	    c.getPostalcode().sendKeys(postalcode);
	    Thread.sleep(2000);
	    c.getContinuebtn().click();
	    Thread.sleep(2000);
	    
	   String expectedPaymentinfo = ex.readPaymentinfo("sheet1", 1, 0);
	   String expectedShippinginfo = ex.readShippinginfo("sheet1", 1, 1);
	   String expectedPrice = ex.readItemPrice("sheet1", 1, 2);
	   String expectedTax = ex.readTax("sheet1", 1, 3);
	   String totalPrice = ex.readTotalprice("sheet1", 1, 4);
	 
	   Assert.assertEquals("SauceCard #31337", expectedPaymentinfo);
	   
	   Assert.assertEquals("Free Pony Express Delivery!", expectedShippinginfo);
	  
	   Assert.assertEquals("$29.99", expectedPrice);
	   
	   Assert.assertEquals("$2.40", expectedTax);
	  
	   Assert.assertEquals("$32.39", totalPrice);
	   
	}

}
