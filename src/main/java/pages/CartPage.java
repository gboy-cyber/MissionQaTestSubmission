package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage extends BasePage {

	@FindBy(className = "cart_quantity")
	List<WebElement> quantityList;
	
	@FindBy(id = "checkout")
	WebElement checkoutButton;

	public CartPage() {
		PageFactory.initElements(driver, this);
	}

	public List<String> getAllQuantities() {
		List<String> quantities = new ArrayList<>();

		for (WebElement qty : quantityList) {
			quantities.add(qty.getText().trim());
		}
		return quantities;
	}
	
	public void removeItem(String itemName){
		driver.findElement(
				By.xpath("//div[text()='"+itemName+"']/ancestor::div[@class='cart_item']//button")).click();
	}
	
	public void clickCheckout(){
		checkoutButton.click();
	}

}
