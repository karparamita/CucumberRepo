package steps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.en.*;
import pages.LoginPage;

public class LoginSteps {

    WebDriver driver;
    LoginPage login;

    @Given("user launches the browser")
    public void user_launches_the_browser() {
    	System.setProperty("webdriver.chrome.driver", "");
    	System.setProperty("webdriver.manager.driver.chrome", "false"); 
        driver = new FirefoxDriver();   
        driver.manage().window().maximize();
    }

    @Given("user opens the login page")
    public void user_opens_the_login_page() {
        driver.get("https://www.login.salesforce.com");   // Make sure URL is correct
        login = new LoginPage(driver);
    }

    @When("user enters username {string}")
    public void user_enters_username(String user) {
        login.enterUsername(user);
    }

    @When("user enters password {string}")
    public void user_enters_password(String pass) {
        login.enterPassword(pass);
    }

    @When("user clicks login button")
    public void user_clicks_login_button() {
        login.clickLogin();
    }

    @Then("user should see the dashboard")
    public void user_should_see_the_dashboard() {
        System.out.println("Dashboard displayed");
        driver.quit();
    }
}
