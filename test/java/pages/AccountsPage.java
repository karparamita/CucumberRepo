package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class AccountsPage {

    WebDriver driver;

    public AccountsPage(WebDriver driver) {
        this.driver = driver;
    }

    

    By AccountsTab = By.id("AccountsTab");
    By NewButton = By.id("NewButton");

    By AccountName = By.id("AccountName");
    By AccountType = By.id("AccountType");
    By CustomerPriority = By.id("CustomerPriority");
    By SaveAccountButton = By.id("SaveAccountButton");

    By CreateNewViewLink = By.id("CreateNewViewLink");
    By ViewName = By.id("ViewName");
    By ViewUniqueName = By.id("ViewUniqueName");
    By SaveViewButton = By.id("SaveViewButton");

    By ViewDropdown = By.id("ViewDropdown");
    By EditViewLink = By.id("EditViewLink");
    By EditViewName = By.id("EditViewName");
    By FilterField = By.id("FilterField");
    By Operator = By.id("Operator");
    By FilterValue = By.id("FilterValue");

    By MergeAccountsLink = By.id("MergeAccountsLink");
    By MergeAccountName = By.id("MergeAccountName");
    By FindAccountsButton = By.id("FindAccountsButton");
    By AccountCheckbox1 = By.id("AccountCheckbox1");
    By AccountCheckbox2 = By.id("AccountCheckbox2");
    By NextButton = By.id("NextButton");
    By MergeButton = By.id("MergeButton");

    By AccountReportLink = By.id("AccountReportLink");
    By DateField = By.id("DateField");
    By FromDate = By.id("FromDate");
    By ToDate = By.id("ToDate");
    By RunReportButton = By.id("RunReportButton");

    By ReportName = By.id("ReportName");
    By ReportUniqueName = By.id("ReportUniqueName");
    By SaveAndRunReportButton = By.id("SaveAndRunReportButton");

    // =====================================
    // ACCOUNTS
    // =====================================

    public void clickAccountsTab() {
        driver.findElement(AccountsTab).click();
    }

    public void clickNewButton() {
        driver.findElement(NewButton).click();
    }

    public void enterAccountName(String accountName) {
        driver.findElement(AccountName).sendKeys(accountName);
    }

    public void selectAccountType(String type) {
        new Select(driver.findElement(AccountType))
                .selectByVisibleText(type);
    }

    public void selectCustomerPriority(String priority) {
        new Select(driver.findElement(CustomerPriority))
                .selectByVisibleText(priority);
    }

    public void clickSaveAccountButton() {
        driver.findElement(SaveAccountButton).click();
    }

    // =====================================
    // CREATE VIEW
    // =====================================

    public void clickCreateNewViewLink() {
        driver.findElement(CreateNewViewLink).click();
    }

    public void enterViewName(String viewName) {
        driver.findElement(ViewName).sendKeys(viewName);
    }

    public void enterViewUniqueName(String uniqueName) {
        driver.findElement(ViewUniqueName).clear();
        driver.findElement(ViewUniqueName).sendKeys(uniqueName);
    }

    public void clickSaveViewButton() {
        driver.findElement(SaveViewButton).click();
    }

    // =====================================
    // EDIT VIEW
    // =====================================

    public void selectViewName(String viewName) {
        new Select(driver.findElement(ViewDropdown))
                .selectByVisibleText(viewName);
    }

    public void clickEditViewLink() {
        driver.findElement(EditViewLink).click();
    }

    public void changeViewName(String newViewName) {
        driver.findElement(EditViewName).clear();
        driver.findElement(EditViewName).sendKeys(newViewName);
    }

    public void selectFilterField(String field) {
        new Select(driver.findElement(FilterField))
                .selectByVisibleText(field);
    }

    public void selectOperator(String operator) {
        new Select(driver.findElement(Operator))
                .selectByVisibleText(operator);
    }

    public void enterFilterValue(String value) {
        driver.findElement(FilterValue).clear();
        driver.findElement(FilterValue).sendKeys(value);
    }

    // =====================================
    // MERGE ACCOUNTS
    // =====================================

    public void clickMergeAccountsLink() {
        driver.findElement(MergeAccountsLink).click();
    }

    public void enterMergeAccountName(String accountName) {
        driver.findElement(MergeAccountName).sendKeys(accountName);
    }

    public void clickFindAccountsButton() {
        driver.findElement(FindAccountsButton).click();
    }

    public void selectFirstTwoAccounts() {
        driver.findElement(AccountCheckbox1).click();
        driver.findElement(AccountCheckbox2).click();
    }

    public void clickNextButton() {
        driver.findElement(NextButton).click();
    }

    public void clickMergeButton() {
        driver.findElement(MergeButton).click();

        // Uncomment if alert appears
        // driver.switchTo().alert().accept();
    }

    // =====================================
    // REPORTS
    // =====================================

    public void clickAccountReportLink() {
        driver.findElement(AccountReportLink).click();
    }

    public void selectCreateDateField() {
        driver.findElement(DateField).click();
    }

    public void selectFromDate() {
        driver.findElement(FromDate).click();
    }

    public void selectToDate() {
        driver.findElement(ToDate).click();
    }

    public void clickRunReportButton() {
        driver.findElement(RunReportButton).click();
    }

    public void enterReportName(String reportName) {
        driver.findElement(ReportName).sendKeys(reportName);
    }

    public void enterReportUniqueName(String reportUniqueName) {
        driver.findElement(ReportUniqueName).clear();
        driver.findElement(ReportUniqueName).sendKeys(reportUniqueName);
    }

    public void clickSaveAndRunReportButton() {
        driver.findElement(SaveAndRunReportButton).click();
    }
}
