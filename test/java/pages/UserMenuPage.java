package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UserMenuPage {

    WebDriver driver;
    WebDriverWait wait;

    public UserMenuPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    By userMenu = By.id("userNavLabel");
    By mySettings = By.linkText("My Settings");
    By personalLink = By.id("PersonalInfo");
    By loginHistory = By.linkText("Login History");
    By downloadHistory = By.linkText("Download login history for last six months");
    By developerConsole = By.linkText("Developer Console");
    By logout = By.linkText("Logout");

    By emailName = By.id("sender_name");
    By emailAddress = By.id("sender_email");
    By autoBCC = By.id("auto_bcc1");
    By saveBtn = By.name("save");

    // User Menu Dropdown
    public void clickUserMenuDropdown() {

        WebElement menu =
                wait.until(ExpectedConditions.elementToBeClickable(userMenu));

        try {
            menu.click();
        }
        catch (Exception e) {

            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", menu);
        }
    }

    // My Settings
    public void clickMySettings() {

        WebElement element =
                wait.until(ExpectedConditions.elementToBeClickable(mySettings));

        element.click();
    }

    // Personal Link
    public void clickPersonalLink() {

        WebElement element =
                wait.until(ExpectedConditions.elementToBeClickable(personalLink));

        element.click();
    }

    // Login History
    public void clickLoginHistory() {

        WebElement element =
                wait.until(ExpectedConditions.elementToBeClickable(loginHistory));

        element.click();
    }

    // Download Login History
    public void clickDownloadLoginHistory() {

        WebElement element =
                wait.until(ExpectedConditions.elementToBeClickable(downloadHistory));

        element.click();
    }

    // Developer Console
    public void clickDeveloperConsole() {

        WebElement element =
                wait.until(ExpectedConditions.elementToBeClickable(developerConsole));

        element.click();
    }

    // Logout
    public void clickLogout() {

        WebElement element =
                wait.until(ExpectedConditions.elementToBeClickable(logout));

        element.click();
    }

    // Email Name
    public void enterEmailName(String name) {

        WebElement element =
                wait.until(ExpectedConditions.visibilityOfElementLocated(emailName));

        element.clear();
        element.sendKeys(name);
    }

    // Email Address
    public void enterEmailAddress(String email) {

        WebElement element =
                wait.until(ExpectedConditions.visibilityOfElementLocated(emailAddress));

        element.clear();
        element.sendKeys(email);
    }

    // Automatic BCC
    public void selectAutoBCC() {

        WebElement element =
                wait.until(ExpectedConditions.elementToBeClickable(autoBCC));

        element.click();
    }

    // Save Button
    public void clickSaveButton() {

        WebElement element =
                wait.until(ExpectedConditions.elementToBeClickable(saveBtn));

        element.click();
    }
}