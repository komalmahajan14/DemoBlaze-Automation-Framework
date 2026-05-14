package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.DriverFactory;

public class Hooks {

    //Setup method initializes browser before every scenario execution
    @Before
    public void setup() {
        DriverFactory.getDriver();
    }

    //Teardown method closes browser after every scenario execution
    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}