package pomPackage;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartsPage 
{
	@FindBy(id="continue-shopping")
	private WebElement continueShopping;
	
	//adding the products in the cart page into a list
	@FindBy(xpath="//div[@class='inventory_item_name']")
	private List<WebElement> itemsInCart;
	
	@FindBy(id="remove-sauce-labs-backpack")
	private WebElement removeBackPack;
	
	@FindBy(xpath="//button[text()='Checkout']")
	private WebElement checkoutBtn;
	
	
	public void initializeCartPageItems(WebDriver driver) {
		 PageFactory.initElements(driver, this);
		}
	
	public WebElement getContinueShopping() {
		return continueShopping;
	}

	//call this method to check if the cart is empty
	public List<WebElement> getItemsInCart() {
		return itemsInCart;
	}

	//call this method to remove the product
	public WebElement getRemoveBackPack() {
		return removeBackPack;
	}

	
	public WebElement getCheckoutBtn() {
		return checkoutBtn;
	}
	

	
	
}
