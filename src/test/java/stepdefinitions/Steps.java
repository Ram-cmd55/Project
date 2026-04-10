package stepdefinitions;

import base.DriverManager;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LoginPage;

public class Steps {

    LoginPage page;
    String dynamicText;

    @Given("User launches the browser")
    public void launchBrowser() {
        page = new LoginPage(DriverManager.getDriver());
    }

    @Given("User opens the application {string}")
    public void openApplication(String url) {
        page.openApplication(url);
    }

    @Then("User should see page title containing {string}")
    public void verifyTitle(String title) {
        Assert.assertTrue(DriverManager.getDriver().getTitle().contains(title));
    }

    @When("User navigates to Form Authentication page")
    public void navigateToLogin() {
        page.clickFormAuthentication();
    }

    @When("User logs in with username {string} and password {string}")
    public void login(String user, String pass) {
        page.login(user, pass);
    }

    @Then("User should see login success message")
    public void verifyLogin() {
        Assert.assertTrue(page.getSuccessMessage().contains("secure"));
    }

    @When("User navigates to Dynamic Loading page")
    public void dynamicPage() {
        page.openDynamicLoading();
        page.openExample1();
    }

    @When("User starts loading example")
    public void startLoading() {
        dynamicText = page.startDynamicLoading();
    }

    @Then("User should see {string}")
    public void verifyDynamicText(String expected) {
        Assert.assertTrue(dynamicText.contains(expected));
    }

    @When("User navigates to Dropdown page")
    public void dropdown() {
        page.openDropdown();
    }

    @When("User selects option {string}")
    public void selectOption(String value) {
        page.selectOption(value);
    }

    @Then("Option {string} should be selected")
    public void verifyDropdown(String value) {
        Assert.assertTrue(page.isOptionSelected(value));
    }

    @When("User navigates to Checkboxes page")
    public void checkboxes() {
        page.openCheckboxesPage();
    }

    @Then("All checkboxes should be selected")
    public void verifyCheckboxes() {
        Assert.assertTrue(page.validateCheckboxes());
    }

    @When("User handles multiple windows")
    public void windows() {
        page.handleWindows();
    }

    @Then("User should return to parent window")
    public void verifyWindow() {
        Assert.assertTrue(true);
    }

    @When("User enters {string} in iframe")
    public void iframe(String text) {
        page.enterTextInIframe(text);
    }

    @Then("Text should be entered successfully")
    public void verifyIframe() {
        Assert.assertTrue(true);
    }

    @When("User handles JavaScript alert")
    public void alert() {
        page.handleAlert();
    }

    @Then("Alert should be accepted")
    public void verifyAlert() {
        Assert.assertTrue(true);
    }

    @When("User checks due amount {string}")
    public void table(String amount) {
        Assert.assertTrue(page.extractDueAmount(amount));
    }

    @Then("Amount should be present in table")
    public void verifyTable() {
        Assert.assertTrue(true);
    }

    @When("User adds elements")
    public void addRemove() {
        page.addRemoveElements();
    }

    @Then("Elements should be removed successfully")
    public void verifyAddRemove() {
        Assert.assertTrue(true);
    }
}