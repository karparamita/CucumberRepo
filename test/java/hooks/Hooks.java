package hooks;

import io.cucumber.java.Before;
import utils.DriverFactory;
import io.cucumber.java.After;
import org.openqa.selenium.WebDriver;

public class Hooks {

    WebDriver driver;

    @Before
    public void setup() {

        String browser = System.getProperty("browser", "chrome");

        driver = DriverFactory.initializeBrowser(browser);
    }

    @After
    public void tearDown() {

        if(driver != null) {
            driver.quit();
        }
    }
}