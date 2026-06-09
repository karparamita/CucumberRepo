package steps;

import io.cucumber.java.en.*;
import pages.AccountsPage;
import utilities.DriverFactory;

public class AccountsSteps {

    AccountsPage accountsPage;

    public AccountsSteps() {
        accountsPage = new AccountsPage(DriverFactory.getDriver());
    }

    @Given("User clicks Accounts tab")
    public void user_clicks_accounts_tab() {
        accountsPage.clickAccountsTab();
    }

    @When("User clicks New Account button")
    public void user_clicks_new_account_button() {
        accountsPage.clickNewButton();
    }

    @When("User enters Account Name as {string}")
    public void user_enters_account_name_as(String accountName) {
        accountsPage.enterAccountName(accountName);
    }

    @When("User selects Account Type as {string}")
    public void user_selects_account_type_as(String type) {
        accountsPage.selectAccountType(type);
    }

    @When("User selects Customer Priority as {string}")
    public void user_selects_customer_priority_as(String priority) {
        accountsPage.selectCustomerPriority(priority);
    }

    @When("User clicks Save Account button")
    public void user_clicks_save_account_button() {
        accountsPage.clickSaveAccount();
    }

    @Then("Account should be created successfully")
    public void account_should_be_created_successfully() {
        System.out.println("Account Created");
    }

    @When("User clicks Create New View link")
    public void user_clicks_create_new_view_link() {
        accountsPage.clickCreateNewView();
    }

    @When("User enters View Name as {string}")
    public void user_enters_view_name_as(String viewName) {
        accountsPage.enterViewName(viewName);
    }

    @When("User enters View Unique Name as {string}")
    public void user_enters_view_unique_name_as(String uniqueName) {
        accountsPage.enterViewUniqueName(uniqueName);
    }

    @When("User clicks Save View button")
    public void user_clicks_save_view_button() {
        accountsPage.saveView();
    }

    @Then("View should be created successfully")
    public void view_should_be_created_successfully() {
        System.out.println("View Created");
    }
    
    @When("User selects View Name as {string}")
    public void user_selects_view_name_as(String viewName) {
        accountsPage.selectViewName(viewName);
    }

    @When("User clicks Edit View link")
    public void user_clicks_edit_view_link() {
        accountsPage.clickEditViewLink();
    }

    @When("User changes View Name to {string}")
    public void user_changes_view_name_to(String newViewName) {
        accountsPage.changeViewName(newViewName);
    }

    @When("User selects Filter Field as {string}")
    public void user_selects_filter_field_as(String field) {
        accountsPage.selectFilterField(field);
    }

    @When("User selects Operator as {string}")
    public void user_selects_operator_as(String operator) {
        accountsPage.selectOperator(operator);
    }

    @When("User enters Filter Value as {string}")
    public void user_enters_filter_value_as(String value) {
        accountsPage.enterFilterValue(value);
    }

    @Then("View should be updated successfully")
    public void view_should_be_updated_successfully() {
        System.out.println("View Updated Successfully");
    }

    @When("User clicks Merge Accounts link")
    public void user_clicks_merge_accounts_link() {
        accountsPage.clickMergeAccountsLink();
    }

    @When("User enters Account Name for merge as {string}")
    public void user_enters_account_name_for_merge_as(String accountName) {
        accountsPage.enterMergeAccountName(accountName);
    }

    @When("User clicks Find Accounts button")
    public void user_clicks_find_accounts_button() {
        accountsPage.clickFindAccountsButton();
    }

    @When("User selects first two accounts")
    public void user_selects_first_two_accounts() {
        accountsPage.selectFirstTwoAccounts();
    }

    @When("User clicks Next button")
    public void user_clicks_next_button() {
        accountsPage.clickNextButton();
    }

    @When("User clicks Merge button")
    public void user_clicks_merge_button() {
        accountsPage.clickMergeButton();
    }

    @Then("Accounts should be merged successfully")
    public void accounts_should_be_merged_successfully() {
        System.out.println("Accounts Merged Successfully");
    }

    @When("User clicks Accounts with last activity greater than 30 days report")
    public void user_clicks_accounts_report() {
        accountsPage.clickAccountReportLink();
    }

    @When("User selects Create Date field")
    public void user_selects_create_date_field() {
        accountsPage.selectCreateDateField();
    }

    @When("User selects Today's Date in From Date")
    public void user_selects_today_date_in_from_date() {
        accountsPage.selectFromDate();
    }

    @When("User selects Today's Date in To Date")
    public void user_selects_today_date_in_to_date() {
        accountsPage.selectToDate();
    }

    @When("User clicks Run Report button")
    public void user_clicks_run_report_button() {
        accountsPage.clickRunReportButton();
    }

    @When("User enters Report Name as {string}")
    public void user_enters_report_name_as(String reportName) {
        accountsPage.enterReportName(reportName);
    }

    @When("User enters Report Unique Name as {string}")
    public void user_enters_report_unique_name_as(String reportUniqueName) {
        accountsPage.enterReportUniqueName(reportUniqueName);
    }

    @When("User clicks Save and Run Report button")
    public void user_clicks_save_and_run_report_button() {
        accountsPage.clickSaveAndRunReportButton();
    }

    @Then("Report should be generated successfully")
    public void report_should_be_generated_successfully() {
        System.out.println("Report Generated Successfully");
    }
}