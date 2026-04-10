package hooks;

import base.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before
    public void beforeScenario() {
        DriverManager.getDriver();
    }

    @After
    public void afterScenario() {
        System.out.println("Closing browser...");
        DriverManager.quitDriver();
    }
}