package pomPackage;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OverViewPage 
{
	@FindBy(xpath="//div[text()='Sauce Labs Backpack']")
	WebElement product;
	
	@FindBy(xpath="//div[text()='SauceCard #31337']")
	WebElement paymentinfo;
	
	@FindBy(xpath="//div[text()='Free Pony Express Delivery!']")
	WebElement shippinginfo;
	
	@FindBy(xpath="//div[@class='summary_subtotal_label']")
	WebElement itemPrice;
	
	@FindBy(xpath="//div[@class='summary_tax_label']")
	WebElement tax;
	
	@FindBy(xpath="//div[@class='summary_total_label']")
	WebElement total;

}
