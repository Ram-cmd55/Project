package stepdefinitions;

import base.DriverManager;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LoginPage;
import Utils.JsonReader;

public class Steps {

    LoginPage page;
    String dynamicText;

    @Given("User launches browser")
    public void user_launches_browser() {
        page = new LoginPage(DriverManager.getDriver());
    }

    @Given("User opens application")
    public void user_opens_application() {
        page.open(JsonReader.get("app","url"));
    }


    @Then("User should see correct page title")
    public void verify_page_title() {
        Assert.assertTrue(
                DriverManager.getDriver().getTitle()
                        .contains(JsonReader.get("app","title")),
                "Page title mismatch"
        );
    }

    @When("User navigates to login page")
    public void navigate_to_login_page() {
    }

    @When("User enters valid credentials")
    public void enter_valid_credentials() {
        page.login(
                JsonReader.get("login","username"),
                JsonReader.get("login","password")
        );
    }

    @Then("User should be logged in successfully")
    public void verify_login_success() {
        Assert.assertTrue(
                page.successMsg().contains(JsonReader.get("login","successText")),
                "Login failed"
        );
    }

    @When("User navigates to dynamic loading page")
    public void navigate_to_dynamic_loading_page() {
        // handled in page method
    }

    @When("User starts dynamic loading")
    public void start_dynamic_loading() {
        dynamicText = page.dynamicLoad();
    }

    @Then("User should see dynamic loading text")
    public void verify_dynamic_loading_text() {
        Assert.assertEquals(
                dynamicText,
                JsonReader.get("dynamic","text"),
                "Dynamic text mismatch"
        );
    }

    @When("User navigates to dropdown page")
    public void navigate_to_dropdown_page() {
    }

    @When("User selects dropdown option")
    public void select_dropdown_option() {
        Assert.assertTrue(
                page.selectDropdown(JsonReader.get("dropdown","option"))
        );
    }

    @Then("Dropdown option should be selected")
    public void verify_dropdown_option() {
        Assert.assertTrue(true); // selection validated above
    }

    @When("User navigates to checkboxes page")
    public void navigate_to_checkboxes_page() {
    }

    @Then("All checkboxes should be selected")
    public void verify_checkboxes_selected() {
        Assert.assertTrue(page.selectAllCheckboxes());
    }

    @When("User handles multiple windows")
    public void handle_multiple_windows() {
        Assert.assertTrue(page.handleWindows());
    }

    @Then("User should return to parent window")
    public void verify_parent_window() {
        Assert.assertTrue(true);
    }

    @When("User enters text in iframe")
    public void enter_text_in_iframe() {
        Assert.assertTrue(
                page.iframeText(JsonReader.get("iframe","text"))
        );
    }

    @Then("Text should be entered in iframe")
    public void verify_iframe_text() {
        Assert.assertTrue(true);
    }

    @When("User triggers JavaScript alert")
    public void trigger_js_alert() {
        Assert.assertTrue(page.alertAccept());
    }

    @Then("Alert should be accepted")
    public void verify_alert() {
        Assert.assertTrue(true);
    }

    @When("User checks table data")
    public void check_table_data() {
        Assert.assertTrue(
                page.tableAmount(JsonReader.get("table","amount"))
        );
    }

    @Then("Required data should be present in table")
    public void verify_table_data() {
        Assert.assertTrue(true);
    }

    @When("User adds and removes elements")
    public void add_and_remove_elements() {
        Assert.assertTrue(page.addRemoveElements());
    }

    @Then("Elements should be handled correctly")
    public void verify_add_remove() {
        Assert.assertTrue(true);
    }
}