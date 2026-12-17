package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends BasePage {
	
	@FindBy(id = "first-name")
	WebElement firstName;

	@FindBy(id = "last-name")
	WebElement lastName;

	@FindBy(id = "postal-code")
	WebElement zipcode;

	@FindBy(id = "continue")
	WebElement continueButton;
	
	
	public CheckoutPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void enterFirstName(String fName) {
		firstName.sendKeys(fName);
	}
	
	public void enterLastName(String lName) {
		lastName.sendKeys(lName);
	}
	
	public void enterZipCode(String zip) {
		zipcode.sendKeys(zip);
	}
	
	public void clickContinue() {
		continueButton.click();
	}

}
