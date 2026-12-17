package stepDefinitions;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.testng.Assert;

import cucumber.api.DataTable;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import io.restassured.response.Response;
import services.LoginService;
import services.UserService;

public class StepDefinition {

	private Response response;

	private UserService userService =
	        new UserService();

	private LoginService loginService =
	        new LoginService();

	private List<Integer> allUserIds =
	        new ArrayList<>();

    @Given("^I get the default list of users for on 1st page$")
    public void iGetTheDefaultListofusers() {
        
    	response = userService.getAllUsers(1);

    }

    @When("I get the list of all users within every page")
    public void iGetTheListOfAllUsers() {
    	int totalPages =response.jsonPath().getInt("total_pages");
    	allUserIds.clear();
        for (int page = 1;page <= totalPages; page++) {

               Response pageResponse = userService.getAllUsers(page);

               allUserIds.addAll( pageResponse.jsonPath().getList("data.id"));
        }
    }

    @Then("I should see total users count equals the number of user ids")
    public void iShouldMatchTotalCount() {
        int totalUsers =
                response.jsonPath()
                        .getInt("total");

        Assert.assertEquals(
                allUserIds.size(),
                totalUsers);

    }

    @Given("I make a search for user (.*)")
    public void iMakeASearchForUser(String sUserID) {
        response =
                userService.getUser(
                        Integer.parseInt(sUserID));

    }

    @Then("I should see the following user data")
    public void IShouldSeeFollowingUserData(DataTable dt) {
        Map<String,String> expected =
                dt.asMaps(
                        String.class,
                        String.class)
                  .get(0);

        Assert.assertEquals(
                response.jsonPath()
                        .getString("data.first_name"),
                expected.get("first_name"));

        Assert.assertEquals(
                response.jsonPath()
                        .getString("data.email"),
                expected.get("email"));
    }

    @Then("I receive error code (.*) in response")
    public void iReceiveErrorCodeInResponse(int responseCode) {
    	
        Assert.assertEquals(
                response.getStatusCode(),
                responseCode);

    }

    @Given("I create a user with following (.*) (.*)")
    public void iCreateUserWithFollowing(String sUsername, String sJob) {
    	
        response =
                userService.createUser( sUsername, sJob);
    }

    @Then("response should contain the following data")
    public void iReceiveErrorCodeInResponse(DataTable dt) {
        Assert.assertNotNull(
                response.jsonPath().get("id"));

        Assert.assertNotNull(
                response.jsonPath().get("createdAt"));

        Assert.assertNotNull(
                response.jsonPath().get("name"));

        Assert.assertNotNull(
                response.jsonPath().get("job"));

    }

    @Given("I login unsuccessfully with the following data")
    public void iLoginSuccesfullyWithFollowingData(DataTable dt) {
        Map<String,String> row =
                dt.asMaps(
                        String.class,
                        String.class)
                  .get(0);

        response =
                loginService.login(
                        row.get("Email"),
                        row.get("Password"));

    }

    @Given("^I wait for the user list to load$")
    public void iWaitForUserListToLoad() {
        response =
                userService.getDelayedUsers();
    }

    @Then("I should see that every user has a unique id")
    public void iShouldSeeThatEveryUserHasAUniqueID() {

        // Please not that we need to check all values are unique in the list.
        List<Integer> ids =
                response.jsonPath()
                        .getList("data.id");

        Set<Integer> uniqueIds =
                new HashSet<>(ids);

        Assert.assertEquals(
                ids.size(),
                uniqueIds.size());
    }

    @Then("^I should get a response code of (\\d+)$")
    public void iShouldGetAResponseCodeOf(int responseCode) {
        Assert.assertEquals(
                response.getStatusCode(),
                responseCode);
    }

    @And("^I should see the following response message:$")
    public void iShouldSeeTheFollowingResponseMessage(DataTable dt) {
    	String actualError =
                response.jsonPath()
                        .getString("error");

        Assert.assertEquals(
                actualError,
                "Missing password");
    }
}
