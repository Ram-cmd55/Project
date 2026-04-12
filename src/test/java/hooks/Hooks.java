package hooks;

import base.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Hooks {

    @Before
    public void beforeScenario() {
        DriverManager.getDriverIfExists();
    }

    @After
    public void afterScenario(Scenario scenario) {

        WebDriver driver = DriverManager.getDriverIfExists();

        if (scenario.isFailed() && driver instanceof TakesScreenshot) {
            try {
                byte[] screenshot =
                        ((TakesScreenshot) driver)
                                .getScreenshotAs(OutputType.BYTES);

                scenario.attach(
                        screenshot,
                        "image/png",
                        "FAILED - " + scenario.getName()
                );
                Allure.getLifecycle().addAttachment(
                        "Failure Screenshot",
                        "image/png",
                        "png",
                        screenshot
                );

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        DriverManager.quitDriver();
    }
}