package utils;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class VerifyUtils {

    //Generic reusable validation method to verify element visibility
    public static void verifyElementVisible(WebElement element, String elementName) {
        Assert.assertTrue(element.isDisplayed(), elementName + " is not visible");
        System.out.println(elementName + " is visible");
    }

    public static void verifyElementEditable(WebElement element, String elementName) {
        Assert.assertTrue(element.isEnabled(), elementName + " is not editable");
        System.out.println(elementName + " is editable");
    }
}