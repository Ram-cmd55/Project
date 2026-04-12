package pages;

import base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.Set;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open(String url) {
        driver.get(url);
    }
    private By formAuth = By.linkText("Form Authentication");
    private By username = By.id("username");
    private By password = By.id("password");
    private By loginBtn = By.cssSelector("button[type='submit']");
    private By flash = By.id("flash");

    public void login(String user, String pass) {
        click(formAuth);
        type(username, user);
        type(password, pass);
        click(loginBtn);
    }

    public String successMsg() {
        return getText(flash);
    }
    private By dynamic = By.linkText("Dynamic Loading");
    private By example1 = By.partialLinkText("Example 1");
    private By startBtn = By.cssSelector("#start button");
    private By hello = By.id("finish");

    public String dynamicLoad() {
        click(dynamic);
        click(example1);
        wait.until(ExpectedConditions.elementToBeClickable(startBtn)).click();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(hello)).getText();
    }
    private By dropdownLink = By.linkText("Dropdown");
    private By dropdown = By.id("dropdown");

    public boolean selectDropdown(String value) {
        click(dropdownLink);
        driver.findElement(dropdown)
                .findElement(By.cssSelector("option[value='" + value + "']")).click();
        return driver.findElement(
                By.cssSelector("option[value='" + value + "'][selected]")
        ).isDisplayed();
    }
    private By checkboxLink = By.linkText("Checkboxes");
    private By checkboxes = By.xpath("//div[@id='checkboxes']//input[@type='checkbox']");

    public boolean selectAllCheckboxes() {
        click(checkboxLink);
        List<WebElement> list = driver.findElements(checkboxes);
        list.forEach(e -> { if (!e.isSelected()) e.click(); });
        return list.stream().allMatch(WebElement::isSelected);
    }

    private By windows = By.linkText("Multiple Windows");
    private By clickHere = By.linkText("Click Here");

    public boolean handleWindows() {
        click(windows);
        String parent = driver.getWindowHandle();
        click(clickHere);

        for (String win : driver.getWindowHandles()) {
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

    public boolean iframeText(String text) {
        click(frames);
        click(iframeLink);
        driver.switchTo().frame(driver.findElement(iframe));
        driver.findElement(body).sendKeys(text);
        driver.switchTo().defaultContent();
        return true;
    }
    private By alerts = By.linkText("JavaScript Alerts");
    private By alertBtn = By.xpath("//button[text()='Click for JS Alert']");

    public boolean alertAccept() {
        click(alerts);
        click(alertBtn);
        driver.switchTo().alert().accept();
        return true;
    }
    private By table = By.linkText("Sortable Data Tables");

    public boolean tableAmount(String amount) {
        click(table);
        return driver.getPageSource().contains(amount);
    }

    private By addRemove = By.linkText("Add/Remove Elements");
    private By addBtn = By.xpath("//button[text()='Add Element']");
    private By deleteBtn = By.className("added-manually");

    public boolean addRemoveElements() {
        click(addRemove);
        click(addBtn);
        click(addBtn);
        int count = driver.findElements(deleteBtn).size();
        driver.findElements(deleteBtn).forEach(WebElement::click);
        return count == 2;
    }
}