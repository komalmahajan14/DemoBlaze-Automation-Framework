package pages;

import base.Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class GooglePage extends Base {

    public GooglePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(how = How.NAME, using = "q")
    public WebElement googleSearchBox;

    @FindBy(how = How.XPATH, using = "//a[contains(@href,'demoblaze.com')]//h3")
    public WebElement demoBlazeSearchResult;
}