package pomPackage;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsPage 
{
@FindBy(id="add-to-cart-sauce-labs-backpack")
private WebElement addbackpack;

@FindBy(xpath="//a[@class='shopping_cart_link']")
private WebElement cartBtn;

@FindBy(xpath="//select[@class='product_sort_container']")
WebElement dropdown;

@FindBy(xpath="//div[@class='inventory_item_name ']")
List<WebElement> productsOfProductPage;




public List<WebElement> getProductsOfProductPage() {
	return productsOfProductPage;
	
}


public WebElement getDropdown() {
	return dropdown;
}



public void initializeProdPaGEWebElements(WebDriver driver)
{
	PageFactory.initElements(driver, this);
}

public WebElement getAddbackpack() {
	return addbackpack;
}

public WebElement getCartBtn() {
	return cartBtn;
}




}
