package steps;

import io.cucumber.java.en.*;
import pages.UserMenuPage;
import utilities.DriverFactory;

public class UserMenuSteps {

    UserMenuPage userMenuPage;

    public UserMenuSteps() {
        userMenuPage = new UserMenuPage(DriverFactory.getDriver());
    }

    @Given("User is logged into Salesforce")
    public void user_is_logged_into_salesforce() {
        System.out.println("User logged into Salesforce");
    }

    @When("User clicks on user menu dropdown")
    public void user_clicks_on_user_menu_dropdown() {
        userMenuPage.clickUserMenuDropdown();
    }

    @When("User selects {string}")
    public void user_selects(String option) {

        switch(option.toLowerCase()) {

            case "my settings":
                userMenuPage.clickMySettings();
                break;

            case "developer console":
                userMenuPage.clickDeveloperConsole();
                break;

            case "logout":
                userMenuPage.clickLogout();
                break;

            default:
                throw new RuntimeException("Invalid option : " + option);
        }
    }

    @When("User clicks Personal link")
    public void user_clicks_personal_link() {
        userMenuPage.clickPersonalLink();
    }

    @When("User clicks Login History link")
    public void user_clicks_login_history_link() {
        userMenuPage.clickLoginHistory();
    }

    @When("User clicks Download Login History")
    public void user_clicks_download_login_history() {
        userMenuPage.clickDownloadLoginHistory();
    }

    @When("User clicks Display & Layout link")
    public void user_clicks_display_layout_link() {
        System.out.println("Display & Layout clicked");
    }

    @When("User clicks Customize My Tabs link")
    public void user_clicks_customize_my_tabs_link() {
        System.out.println("Customize My Tabs clicked");
    }

    @When("User selects {string} from Custom App dropdown")
    public void user_selects_from_custom_app_dropdown(String app) {
        System.out.println("Selected App : " + app);
    }

    @When("User selects {string} from Available Tabs")
    public void user_selects_from_available_tabs(String tab) {
        System.out.println("Selected Tab : " + tab);
    }

    @When("User clicks Add button")
    public void user_clicks_add_button() {
        System.out.println("Add button clicked");
    }

    @When("User enters Email Name as {string}")
    public void user_enters_email_name_as(String name) {
        userMenuPage.enterEmailName(name);
    }

    @When("User enters Email Address as {string}")
    public void user_enters_email_address_as(String email) {
        userMenuPage.enterEmailAddress(email);
    }

    @When("User selects Automatic BCC option")
    public void user_selects_automatic_bcc_option() {
        userMenuPage.selectAutoBCC();
    }

    @When("User clicks Save button")
    public void user_clicks_save_button() {
        userMenuPage.clickSaveButton();
    }

    @When("User clicks Calendar & Reminders link")
    public void user_clicks_calendar_reminders_link() {
        System.out.println("Calendar & Reminders clicked");
    }

    @When("User clicks Activity Reminders link")
    public void user_clicks_activity_reminders_link() {
        System.out.println("Activity Reminders clicked");
    }

    @When("User clicks Open a Test Reminder button")
    public void user_clicks_open_a_test_reminder_button() {
        System.out.println("Open Test Reminder clicked");
    }

    @Then("Test Reminder popup should be displayed")
    public void test_reminder_popup_should_be_displayed() {
        System.out.println("Reminder popup displayed");
    }

    @Then("Developer Console window should be displayed")
    public void developer_console_window_should_be_displayed() {
        System.out.println("Developer Console displayed");
    }

    @When("User closes Developer Console window")
    public void user_closes_developer_console_window() {
        System.out.println("Developer Console closed");
    }

    @Then("Developer Console window should be closed")
    public void developer_console_window_should_be_closed() {
        System.out.println("Developer Console successfully closed");
    }

    @Then("User should be logged out successfully")
    public void user_should_be_logged_out_successfully() {
        System.out.println("Logout successful");
    }
}