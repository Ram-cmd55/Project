package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;
import java.util.Set;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void openApplication(String url) {
        driver.get(url);
        driver.manage().window().maximize();
    }

    private By formAuth = By.linkText("Form Authentication");
    private By username = By.id("username");
    private By password = By.id("password");
    private By loginBtn = By.cssSelector("button[type='submit']");
    private By successMsg = By.id("flash");

    public void clickFormAuthentication() {
        click(formAuth);
    }

    public void login(String user, String pass) {
        type(username, user);
        type(password, pass);
        click(loginBtn);
    }

    public String getSuccessMessage() {
        return getText(successMsg);
    }

    private By dynamicLoading = By.linkText("Dynamic Loading");
    private By example1 = By.partialLinkText("Example 1");
    private By startBtn = By.cssSelector("#start button");
    private By helloWorld = By.id("finish");

    public void openDynamicLoading() {
        click(dynamicLoading);
    }

    public void openExample1() {
        click(example1);
        wait.until(ExpectedConditions.visibilityOfElementLocated(startBtn)); // ✅ ADD THIS
    }

    public String startDynamicLoading() {
        wait.until(ExpectedConditions.elementToBeClickable(startBtn)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(helloWorld));
        return driver.findElement(helloWorld).getText();
    }

    private By dropdownLink = By.linkText("Dropdown");
    private By dropdown = By.id("dropdown");

    public void openDropdown() {
        click(dropdownLink);
    }

    public void selectOption(String value) {
        driver.findElement(dropdown)
                .findElement(By.cssSelector("option[value='" + value + "']")).click();
    }

    public boolean isOptionSelected(String value) {
        return driver.findElement(
                By.cssSelector("option[value='" + value + "'][selected]")
        ).isDisplayed();
    }

    private By checkboxesLink = By.linkText("Checkboxes");
    private By checkboxes = By.cssSelector("input[type='checkbox']");

    public void openCheckboxesPage() {
        wait.until(ExpectedConditions.elementToBeClickable(checkboxesLink)).click();
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(checkboxes));
    }

    public boolean validateCheckboxes() {

        List<WebElement> list = driver.findElements(checkboxes);

        for (WebElement box : list) {
            if (!box.isSelected()) {
                box.click();
            }
        }

        return list.stream().allMatch(WebElement::isSelected);
    }



    private By windowsLink = By.linkText("Multiple Windows");
    private By clickHere = By.linkText("Click Here");

    public boolean handleWindows() {
        click(windowsLink);
        String parent = driver.getWindowHandle();
        click(clickHere);

        Set<String> windows = driver.getWindowHandles();
        for (String win : windows) {
            if (!win.equals(parent)) {
                driver.switchTo().window(win);
                driver.close();
            }
        }
        driver.switchTo().window(parent);
        return true;
    }


    private By frames = By.linkText("Frames");
    private By iframeLink = By.linkText("iFrame");
    private By iframe = By.id("mce_0_ifr");
    private By body = By.id("tinymce");

    public void enterTextInIframe(String text) {
        click(frames);
        click(iframeLink);
        driver.switchTo().frame(driver.findElement(iframe));
        driver.findElement(body).sendKeys(text);
        driver.switchTo().defaultContent();
    }


    private By alertsLink = By.linkText("JavaScript Alerts");
    private By jsAlertBtn = By.xpath("//button[text()='Click for JS Alert']");

    public void handleAlert() {
        click(alertsLink);
        click(jsAlertBtn);
        driver.switchTo().alert().accept();
    }


    private By tableLink = By.linkText("Sortable Data Tables");

    public boolean extractDueAmount(String amount) {
        click(tableLink);
        return driver.getPageSource().contains(amount);
    }


    private By addRemove = By.linkText("Add/Remove Elements");
    private By addBtn = By.xpath("//button[text()='Add Element']");
    private By deleteBtn = By.className("added-manually");

    public int addRemoveElements() {
        click(addRemove);
        click(addBtn);
        click(addBtn);
        int count = driver.findElements(deleteBtn).size();
        driver.findElements(deleteBtn).forEach(WebElement::click);
        return count;
    }
}