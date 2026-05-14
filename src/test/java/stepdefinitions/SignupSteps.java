package stepdefinitions;

import flows.SignupFlow;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import utils.DriverFactory;

public class SignupSteps {

    WebDriver driver = DriverFactory.getDriver();

    SignupFlow signupFlow = new SignupFlow(driver);


    @And("User clicks on signup button")
    public void user_clicks_on_signup_button() {
        signupFlow.clickSignupButton();
    }


    @And("User enters dynamic signup credentials")
    public void user_enters_dynamic_signup_credentials() {
        signupFlow.enterDynamicSignupCredentials();
    }


    @And("User enters existing signup credentials")
    public void user_enters_existing_signup_credentials() {
        signupFlow.enterExistingSignupCredentials();
    }


    @And("User clicks signup submit button")
    public void user_clicks_signup_submit_button() {
        signupFlow.clickSignupSubmitButton();
    }


    @Then("Signup success popup should be displayed")
    public void signup_success_popup_should_be_displayed() {
        signupFlow.verifySignupSuccessPopup();
    }

    @Then("Existing user popup should be displayed")
    public void existing_user_popup_should_be_displayed() {
        signupFlow.verifyExistingUserPopup();
    }

    @And("User accepts signup popup")
    public void user_accepts_signup_popup() {
        signupFlow.acceptPopup();
    }

    @Then("Signup username and password fields should be visible and editable")
    public void signup_username_and_password_fields_should_be_visible_and_editable() {
        signupFlow.verifySignupFieldsVisibleAndEditable();
    }

    @When("User enters valid username {string}")
    public void user_enters_valid_username(String username) {
        signupFlow.enterValidUsername(username);
    }

    @Then("Username {string} should be entered successfully")
    public void username_should_be_entered_successfully(String username) {
        signupFlow.verifyEnteredUsername(username);
    }
}