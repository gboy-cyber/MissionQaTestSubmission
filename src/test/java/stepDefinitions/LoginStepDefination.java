package stepDefinitions;

import java.util.List;

import cucumber.api.DataTable;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import mission.iniClass;
import pages.HomePage;
import pages.LoginPage;

public class LoginStepDefination {
	
    @Given("^I am on the home page$")
    public void iAmOnTheHomePage() {
        HomePage.homePage();
    }
	@Given("^I login in with the following details$")
	public void i_login_in_with_the_following_details(DataTable table) throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    // For automatic transformation, change DataTable to one of
	    // List<YourType>, List<List<E>>, List<Map<K,V>> or Map<K,V>.
	    // E,K,V must be a scalar (String, Integer, Date, enum etc)	
	    List<List<String>> data = table.asLists(String.class);
	    String username = data.get(1).get(0);
	    String password = data.get(1).get(1);
	    
	    iniClass.loginPage.login(username,password);
	    
	}
}
