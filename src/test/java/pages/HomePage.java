package pages;

import base.Base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class HomePage extends Base {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(how = How.ID, using = "nava")
    public WebElement homePageLogo;

    @FindBy(how = How.LINK_TEXT, using = "CATEGORIES")
    public WebElement categoriesText;

    @FindBy(how = How.CSS, using = "#tbodyid")
    public WebElement welcomeText;
}