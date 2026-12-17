package stepDefinitions;

import org.testng.Assert;

import cucumber.api.java.en.Then;
import mission.iniClass;
import pages.OverviewPage;

public class OverviewStepDefination {
	
	@Then("^Item total will be equal to the total of items on the list$")
	public void item_total_will_be_equal_to_the_total_of_items_on_the_list() throws Throwable {
	    Assert.assertEquals(iniClass.overviewPage.calculateTotalPrice(), iniClass.overviewPage.getItemTotal());
	}

	@Then("^a Tax rate of (\\d+) % is applied to the total$")
	public void a_Tax_rate_of_is_applied_to_the_total(int taxPercent) throws Throwable {
		 Assert.assertEquals(iniClass.overviewPage.getTotalTax(), iniClass.overviewPage.calcTotalTax(taxPercent));
	}

}
