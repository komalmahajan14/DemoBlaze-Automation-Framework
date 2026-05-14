package pages;

import base.Base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class SignupPage extends Base {

    public SignupPage(WebDriver driver) {

        super(driver);
    }

    @FindBy(how = How.ID, using = "signin2")
    public WebElement signupButton;

    @FindBy(how = How.ID, using = "sign-username")
    public WebElement signupUsername;

    @FindBy(how = How.ID, using = "sign-password")
    public WebElement signupPassword;

    @FindBy(how = How.XPATH, using = "//button[text()='Sign up']")
    public WebElement signupSubmitButton;
}