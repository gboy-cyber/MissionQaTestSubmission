package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage extends BasePage {

	@FindBy(className = "shopping_cart_link")
	WebElement moveToCartLink;
	
	@FindBy(className = "shopping_cart_badge")
	WebElement totalItem;

	public ProductPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void addItem(String itemName){
	    driver.findElement(
	            By.xpath("//div[text()='" + itemName +"']/ancestor::div[@class='inventory_item']//button")).click();
	}
	
	public int getCartCount(){
	    return Integer.parseInt(totalItem.getText());
	}
	
	public void clickOnMoveToCartIconLink(){
		moveToCartLink.click();
	}
	
}
