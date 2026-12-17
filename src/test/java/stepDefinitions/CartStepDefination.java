package stepDefinitions;

import java.util.List;

import org.testng.Assert;

import cucumber.api.DataTable;
import cucumber.api.java.en.Given;
import mission.iniClass;
import pages.CartPage;

public class CartStepDefination {
	
	@Given("^I verify that the QTY count for each item should be (\\d+)$")
	public void i_verify_that_the_QTY_count_for_each_item_should_be(int expectedQty) throws Throwable {
	    List<String> quantities = iniClass.cartPage.getAllQuantities();
	    for (String qty : quantities) {
	        Assert.assertEquals(qty, String.valueOf(expectedQty));
	    }
	}

	@Given("^I remove the following item:$")
	public void i_remove_the_following_item(DataTable table) throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    // For automatic transformation, change DataTable to one of
	    // List<YourType>, List<List<E>>, List<Map<K,V>> or Map<K,V>.
	    // E,K,V must be a scalar (String, Integer, Date, enum etc)
		List<String> items = table.asList(String.class);
		for (String item : items) {
			iniClass.cartPage.removeItem(item);
		}
	}

	@Given("^I click on the CHECKOUT button$")
	public void i_click_on_the_CHECKOUT_button() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
		iniClass.cartPage.clickCheckout();
	}
}
