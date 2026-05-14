package stepdefinitions;

import flows.GoogleFlow;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import utils.DriverFactory;

public class CommonSteps {

    WebDriver driver = DriverFactory.getDriver();

    GoogleFlow googleFlow = new GoogleFlow(driver);

    @When("User navigates to DemoBlaze application through Google search")
    public void user_navigates_to_demo_blaze_application_through_google_search() {
        googleFlow.navigateToDemoBlazeApplication();
    }

    @Then("DemoBlaze homepage should load successfully")
    public void demo_blaze_homepage_should_load_successfully() {
        googleFlow.verifyHomePageLoaded();
    }

    @Then("Welcome greeting should be displayed")
    public void welcome_greeting_should_be_displayed() {
        googleFlow.verifyWelcomeMessage();
    }

    @Then("Obsolete welcome message should not be displayed")
    public void obsolete_welcome_message_should_not_be_displayed() {
        googleFlow.verifyInvalidWelcomeMessage();
    }
}