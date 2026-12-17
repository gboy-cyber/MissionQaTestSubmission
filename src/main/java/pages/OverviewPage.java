package pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OverviewPage extends BasePage {

	@FindBy(xpath = "//div[@class='inventory_item_price']")
	private List<WebElement> priceList;
	
	@FindBy(className = "summary_subtotal_label")
	WebElement itemTotal;
	
	@FindBy(className = "summary_tax_label")
	WebElement tax;

	public OverviewPage() {
		PageFactory.initElements(driver, this);
	}

	public double calculateTotalPrice() {
		double sum = 0.0d;
		for (WebElement price : priceList) {
		    String totalText = price.getText().trim();
		    String amount = totalText.replaceAll("[^0-9.]", "");
		    sum = sum + Double.parseDouble(amount);
		}
		return sum;
	}
	
	public double getItemTotal() {
	    String totalAmountText = itemTotal.getText();
	    String amount = totalAmountText.replaceAll("[^0-9.]", "");
	    return Double.parseDouble(amount);
	}
	
	public double calcTotalTax(int taxPercent) {
		if (taxPercent < 0) {
	        throw new IllegalArgumentException("Tax percentage cannot be negative.");
	    }

	    double totalPrice = calculateTotalPrice();
	    double taxAmount = totalPrice * (taxPercent / 100.0);
	    return Math.round(taxAmount * 100.0) / 100.0;
	}
	
	
	
	public double getTotalTax() {
	    String totalTaxText = tax.getText();
	    String amount = totalTaxText.replaceAll("[^0-9.]", "");
	    return Double.parseDouble(amount);
	}
	
	
}
