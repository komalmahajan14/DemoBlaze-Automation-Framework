package stepdefinitions;

import flows.GoogleFlow;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import utils.DriverFactory;

public class HomeSteps {

    WebDriver driver =
            DriverFactory.getDriver();

    GoogleFlow googleFlow = new GoogleFlow(driver);

    @Given("User launches browser")
    public void user_launches_browser() {
        System.out.println("Browser launched successfully");
    }

    @When("User opens Google homepage")
    public void user_opens_google_homepage() {
        googleFlow.openGoogleHomepage();
    }

    @When("User searches for DemoBlaze URL")
    public void user_searches_for_demo_blaze_url() {
        googleFlow.searchDemoBlazeUrl();
    }

    @Then("Related search results should be displayed")
    public void related_search_results_should_be_displayed() {
        googleFlow.verifySearchResultsDisplayed();
    }

    @When("User clicks on DemoBlaze search result")
    public void user_clicks_on_demo_blaze_search_result() {
        googleFlow.clickDemoBlazeSearchResult();
    }
}