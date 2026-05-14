package flows;

import org.apache.commons.logging.Log;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.SignupPage;
import utils.BrowserActions;
import utils.ExcelUtils;
import utils.WaitUtils;
import utils.VerifyUtils;
import org.slf4j.Logger;
import utils.LogUtils;

public class SignupFlow {

    WebDriver driver;

    SignupPage signupPage;

    String generatedUsername;

    private static final Logger log = LogUtils.getLogger(SignupFlow.class);

    public SignupFlow(WebDriver driver) {

        this.driver = driver;

        signupPage = new SignupPage(driver);
    }


    public void clickSignupButton() {
        WaitUtils.waitForElementVisible(driver, signupPage.signupButton);
        BrowserActions.click(signupPage.signupButton, "Signup Button");
    }

    public void verifySignupFieldsVisibleAndEditable() {
        WaitUtils.waitForElementVisible(driver, signupPage.signupUsername);
        VerifyUtils.verifyElementVisible(signupPage.signupUsername, "Signup Username Field");
        VerifyUtils.verifyElementEditable(signupPage.signupUsername, "Signup Username Field");
        VerifyUtils.verifyElementVisible(signupPage.signupPassword, "Signup Password Field");
        VerifyUtils.verifyElementEditable(signupPage.signupPassword, "Signup Password Field");
        log.info("Signup fields validation completed successfully");
    }

    /* Dynamic username generation is used
       to avoid duplicate signup failures
       during repeated executions */
    public void enterDynamicSignupCredentials() {
        generatedUsername = "user" + System.currentTimeMillis() + "@test.com";;
        WaitUtils.waitForElementVisible(driver, signupPage.signupUsername);
        BrowserActions.input(signupPage.signupUsername, generatedUsername, "Signup Username");
        BrowserActions.input(signupPage.signupPassword, "test123", "Signup Password");
        log.info("Dynamic signup credentials entered successfully");
    }

    public void enterExistingSignupCredentials() {
        WaitUtils.waitForElementVisible(driver, signupPage.signupUsername);
        BrowserActions.input(signupPage.signupUsername, ExcelUtils.getCellData("SignupData", 1, 1), "Existing Username");
        BrowserActions.input(signupPage.signupPassword, ExcelUtils.getCellData("SignupData", 1, 2), "Existing Password");
        log.info("Existing signup credentials entered successfully");
    }

    public void clickSignupSubmitButton() {
        BrowserActions.click(signupPage.signupSubmitButton, "Signup Submit Button");
    }


    public void verifySignupSuccessPopup() {
        WaitUtils.waitForAlert(driver);
        Alert alert = driver.switchTo().alert();
        String alertMessage = alert.getText();
        Assert.assertEquals(alertMessage, "Sign up successful.");
        log.info("Signup success popup verified successfully");
    }

    public void verifyExistingUserPopup() {
        WaitUtils.waitForAlert(driver);
        Alert alert = driver.switchTo().alert();
        String alertMessage = alert.getText();
        Assert.assertEquals(alertMessage, "This user already exist.");
        log.info("Existing user popup verified successfully");
    }

    public void acceptPopup() {
        Alert alert = driver.switchTo().alert();
        alert.accept();
        log.info("Popup accepted successfully");
    }

    public void enterValidUsername(String username) {
        BrowserActions.input(signupPage.signupUsername, username, "Signup Username");
        log.info("Valid username entered successfully");
    }

    public void verifyEnteredUsername(String expectedUsername) {
            String actualUsername = signupPage.signupUsername.getAttribute("value");
            Assert.assertEquals(actualUsername, expectedUsername, "Entered username is not matching");
            log.info("Entered username verified successfully");
    }
}