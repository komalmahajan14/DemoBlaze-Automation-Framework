package utils;

import org.openqa.selenium.WebElement;


public class BrowserActions {

    public static void input(WebElement element, String value, String elementName) {
        element.clear();
        element.sendKeys(value);
        System.out.println(value + " entered in " + elementName);
    }

    public static void click(WebElement element, String elementName) {
        element.click();
        System.out.println(elementName + " clicked successfully");
    }
}