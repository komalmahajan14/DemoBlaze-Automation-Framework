package flows;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.GooglePage;
import pages.HomePage;
import utils.BrowserActions;
import utils.ConfigReader;
import utils.WaitUtils;
import org.slf4j.Logger;
import utils.LogUtils;

public class GoogleFlow {

    WebDriver driver;

    GooglePage googlePage;

    HomePage homePage;

    private static final Logger log = LogUtils.getLogger(GoogleFlow.class);

    public GoogleFlow(WebDriver driver) {

        this.driver = driver;

        googlePage = new GooglePage(driver);

        homePage = new HomePage(driver);
    }

    public void openGoogleHomepage() {
        driver.get(ConfigReader.getProperty("googleUrl"));
    }

    public void searchDemoBlazeUrl() {
        WaitUtils.waitForElementVisible(driver, googlePage.googleSearchBox);
        BrowserActions.input(googlePage.googleSearchBox, ConfigReader.getProperty("applicationUrl"), "Google Search Box");
        googlePage.googleSearchBox.sendKeys(Keys.ENTER);
    }

    public void verifySearchResultsDisplayed() {
        WaitUtils.waitForElementVisible(driver, googlePage.demoBlazeSearchResult);
        Assert.assertTrue(googlePage.demoBlazeSearchResult.isDisplayed());
        log.info("Google search results displayed successfully");
    }

    public void clickDemoBlazeSearchResult() {
        WaitUtils.waitForElementClickable(driver, googlePage.demoBlazeSearchResult);
        googlePage.demoBlazeSearchResult.click();
        log.info("Clicked DemoBlaze search result");
    }

    public void verifyHomePageLoaded() {
        WaitUtils.waitForElementVisible(driver, homePage.homePageLogo);
        Assert.assertTrue(homePage.homePageLogo.isDisplayed(), "DemoBlaze homepage not displayed");
        Assert.assertTrue(driver.getTitle().contains(ConfigReader.getProperty("expectedTitle")));
        log.info("DemoBlaze homepage loaded successfully");
    }

    public void verifyWelcomeMessage() {
        WaitUtils.waitForElementVisible(driver, homePage.categoriesText);
        Assert.assertTrue(homePage.categoriesText.isDisplayed(), "Homepage categories section not displayed");
        log.info("Homepage greeting/content verified successfully");
    }

    public void verifyInvalidWelcomeMessage() {
        String homePageContent = homePage.welcomeText.getText();
        Assert.assertFalse(homePageContent.contains("Welcome to Demo_blaze"), "Invalid welcome message displayed");
        log.info("Obsolete welcome message validation completed");
    }

    //Common reusable navigation flow implemented for all test scenarios
    public void navigateToDemoBlazeApplication() {
        openGoogleHomepage();
        searchDemoBlazeUrl();
        verifySearchResultsDisplayed();
        clickDemoBlazeSearchResult();
        verifyHomePageLoaded();
    }
}