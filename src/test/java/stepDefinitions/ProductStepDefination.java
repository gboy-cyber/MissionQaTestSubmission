package stepDefinitions;

import java.util.List;

import org.testng.Assert;

import cucumber.api.DataTable;
import cucumber.api.java.en.Given;
import mission.iniClass;
import pages.ProductPage;

public class ProductStepDefination {

	@Given("^I add the following items to the basket$")
	public void i_add_the_following_items_to_the_basket(DataTable table) throws Throwable {
		// Write code here that turns the phrase above into concrete actions
		// For automatic transformation, change DataTable to one of
		// List<YourType>, List<List<E>>, List<Map<K,V>> or Map<K,V>.
		// E,K,V must be a scalar (String, Integer, Date, enum etc)
		List<String> items = table.asList(String.class);
		for (String item : items) {
			iniClass.productPage.addItem(item);
		}
	}

	@Given("^I  should see (\\d+) items added to the shopping cart$")
	public void i_should_see_items_added_to_the_shopping_cart(int expectedCount) throws Throwable {
		Assert.assertEquals(iniClass.productPage.getCartCount(), expectedCount);
	}

	@Given("^I click on the shopping cart$")
	public void i_click_on_the_shopping_cart() throws Throwable {
		iniClass.productPage.clickOnMoveToCartIconLink();
	}

}
