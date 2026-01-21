package com.automation.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Map;

public class WebTablesPage extends BasePage {
    
    // Locators
    private final By addButton = By.id("addNewRecordButton");
    private final By searchBox = By.id("searchBox");
    private final By firstNameInput = By.id("firstName");
    private final By lastNameInput = By.id("lastName");
    private final By emailInput = By.id("userEmail");
    private final By ageInput = By.id("age");
    private final By salaryInput = By.id("salary");
    private final By departmentInput = By.id("department");
    private final By submitButton = By.id("submit");
    private final By dataTable = By.className("rt-table");
    private final By tableRows = By.cssSelector(".rt-tbody .rt-tr-group");
    private final By tableData = By.cssSelector(".rt-td");
    private final By editButton = By.cssSelector("[id^='edit-record']");
    private final By deleteButton = By.cssSelector("[id^='delete-record']");
    private final By registrationModal = By.id("registration-form-modal");
    
    public WebTablesPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public boolean isAt() {
        try {
            selenium.waitForElementVisible(addButton);
            return selenium.getCurrentUrl().contains("/webtables");
        } catch (Exception e) {
            return false;
        }
    }
    
    public void clickAddButton() {
        selenium.click(addButton);
    }

    public void clickEditButton() {
        selenium.click(editButton);
    }

    public void clickDeleteButton() {
        selenium.click(deleteButton);
    }
    
    public void searchFor(String text) {
        selenium.type(searchBox, text);
    }

    public void fillRegistrationForm(
            String firstName,
            String lastName,
            String email,
            String age,
            String salary,
            String department
    ) {
        selenium.type(firstNameInput, firstName);
        selenium.type(lastNameInput, lastName);
        selenium.type(emailInput, email);
        selenium.type(ageInput, age);
        selenium.type(salaryInput, salary);
        selenium.type(departmentInput, department);
    }
    

    public void editRegistrationForm(Map<By, String> fieldsToEdit) {
        for (Map.Entry<By, String> field : fieldsToEdit.entrySet()) {
            selenium.type(field.getKey(), field.getValue());
        }
    }

    public void editRegistrationForm(By locator, String value, Object... lvPairsRow) {
        selenium.type(locator, value);
        if (lvPairsRow == null || lvPairsRow.length == 0)
            return;
        if (lvPairsRow.length % 2 != 0) {
            throw new IllegalArgumentException("Check input pairs. One argument is missing.");
        }
        for (int i = 0; i < lvPairsRow.length; i += 2) {
            Object lctr = lvPairsRow[i];
            Object vle = lvPairsRow[i + 1];
            if (!(lctr instanceof By) || !(vle instanceof String)) {
                throw new IllegalArgumentException("Check types of arguments. Accepted are (By locator, String value)");
            }
            selenium.type((By) lctr, (String) vle);
        }
    }

    public By getFirstNameInput() {
        return firstNameInput;
    }

    public By getLastNameInput() {
        return lastNameInput;
    }

    public By getEmailInput() {
        return emailInput;
    }

    public By getAgeInput() {
        return ageInput;
    }

    public By getSalaryInput() {
        return salaryInput;
    }

    public By getDepartmentInput() {
        return departmentInput;
    }

    private void typeValue(By locator, String value) {
        selenium.type(locator, value);
    }

    public boolean isRegistrationFormPresent() {
            return selenium.isDisplayed(registrationModal);
    }
    
    public void submitForm() {
        selenium.click(submitButton);
    }
    
    public boolean isTableDisplayed() {
        return selenium.isDisplayed(dataTable);
    }
    
    public boolean isSearchResultVisible(String text) {
        String pageSource = driver.getPageSource();
        return pageSource.contains(text);
    }

    public boolean searchTableByFirstName(String firstName) {
        try {
            List<WebElement> rows = driver.findElements(tableRows);
            
            for (WebElement row : rows) {
                String rowText = row.getText();
                // Skip empty rows
                if (!rowText.trim().isEmpty()) {
                    // Get all cells in the row
                    List<WebElement> cells = row.findElements(tableData);
                    
                    // First column (index 0) contains the first name
                    if (!cells.isEmpty()) {
                        String firstNameCell = cells.get(0).getText().trim();
                        if (firstNameCell.equals(firstName)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public String getTableRowDataByFirstName(String firstName) {
        try {
            List<WebElement> rows = driver.findElements(tableRows);
            
            for (WebElement row : rows) {
                String rowText = row.getText();
                if (!rowText.trim().isEmpty()) {
                    List<WebElement> cells = row.findElements(tableData);

                    if (!cells.isEmpty()) {
                        String firstNameCell = cells.get(0).getText().trim();
                        if (firstNameCell.equals(firstName)) {
                            return rowText;
                        }
                    }
                }
            }
            return "";
        } catch (Exception e) {
            return "";
        }
    }

    public void clickFunctionByFirstName(String firstName, String function) {
        try {
            List<WebElement> rows = driver.findElements(tableRows);
            boolean found = false;

            for (WebElement row : rows) {
                String rowText = row.getText().trim();
                // Skip empty rows
                if (rowText.isEmpty()) continue;
                // Get all cells in the current row
                List<WebElement> cells = row.findElements(tableData);
                // Ensure the row has at least one cell before accessing
                if (cells.isEmpty()) continue;
                String firstNameCell = cells.get(0).getText().trim();
                if (firstNameCell.equalsIgnoreCase(firstName)) {
                    found = true;

                    switch (function.toLowerCase()) {
                        case "delete":
                            clickDeleteButton();
                            break;
                        case "edit":
                            clickEditButton();
                            break;
                        default:
                            throw new IllegalArgumentException("Invalid function: " + function);
                    }
                    break; // Stop after first match
                }
            }
            if (!found) {
                throw new RuntimeException("Name '" + firstName + "' not found in table");
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to perform '" + function + "' for: " + firstName, e);
        }
    }
}
