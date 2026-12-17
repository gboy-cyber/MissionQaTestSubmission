package stepDefinitions;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.When;
import mission.iniClass;
import pages.CheckoutPage;

public class CheckoutStepDefination {
	
	@Given("^I type \"([^\"]*)\" for First Name$")
	public void i_type_for_First_Name(String fname) throws Throwable {
	    iniClass.checkoutPage.enterFirstName(fname);
	}

	@Given("^I type \"([^\"]*)\" for Last Name$")
	public void i_type_for_Last_Name(String lName) throws Throwable {
		iniClass.checkoutPage.enterLastName(lName);
	}

	@Given("^I type \"([^\"]*)\" for ZIP/Postal Code$")
	public void i_type_for_ZIP_Postal_Code(String zipcode) throws Throwable {
		iniClass.checkoutPage.enterZipCode(zipcode);
	}

	@When("^I click on the CONTINUE button$")
	public void i_click_on_the_CONTINUE_button() throws Throwable {
		iniClass.checkoutPage.clickContinue();
	}

}
