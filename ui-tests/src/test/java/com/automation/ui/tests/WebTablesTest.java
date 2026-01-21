package com.automation.ui.tests;

import com.automation.ui.base.BaseTest;
import com.automation.ui.pages.WebTablesPage;
import org.testng.Assert;
import org.testng.annotations.Test;


public class WebTablesTest extends BaseTest {

    @Test(description = "Verify web tables page loads successfully")
    public void testSuccessfulLogin() {
        logger.info("Starting test: testSuccessfulLogin");
        // Navigate to webtables page
        WebTablesPage webTablesPage = new WebTablesPage(driver);
        navigateTo("/webtables");
        // Verify location & presence of the table
        Assert.assertTrue(webTablesPage.isAt(), "Not on web tables page");
        Assert.assertTrue(webTablesPage.isTableDisplayed(), "Table not displayed");
    }

    @Test(description = "Verify search functionality in webtable")
    public void testInvalidLogin() {
        logger.info("Starting test: testInvalidLogin");
        // Navigate to webtables page
        WebTablesPage webTablesPage = new WebTablesPage(driver);
        navigateTo("/webtables");

        webTablesPage.searchFor("Cierra");
        Assert.assertTrue(webTablesPage.isSearchResultVisible("Cierra"), "Search result not found");
    }

    @Test(description = "Add a record")
    public void testAddRecord() {
        logger.info("Starting test: testAddRecord");
        // Navigate to webtables page
        WebTablesPage webTablesPage = new WebTablesPage(driver);
        navigateTo("/webtables");
        // Verify location & presence of the table
        Assert.assertTrue(webTablesPage.isAt(), "Not on web tables page");
        Assert.assertTrue(webTablesPage.isTableDisplayed(), "Table not displayed");
        // Add a record
        webTablesPage.clickAddButton();
        Assert.assertTrue(webTablesPage.isRegistrationFormPresent(), "Registration form not displayed");
        webTablesPage.fillRegistrationForm(
                "Admin1",
                "Admin2|",
                "email@dsas.df",
                "32",
                "2000",
                "math"
        );
        webTablesPage.submitForm();
        Assert.assertTrue(webTablesPage.isTableDisplayed(), "Table is not displayed");
        // Verify that the record is in the table
        Assert.assertTrue(webTablesPage.searchTableByFirstName("Admin1"), "User is not present");
    }

    @Test(description = "Edit records")
    public void testEditRecord() {
        logger.info("Starting test: testEditRecord");
        WebTablesPage webTablesPage = new WebTablesPage(driver);
        navigateTo("/webtables");
        Assert.assertTrue(webTablesPage.isAt(), "Not on web tables page");
        Assert.assertTrue(webTablesPage.isTableDisplayed(), "Table not displayed");

        logger.info("Edit single field - age");
        webTablesPage.clickFunctionByFirstName("Cierra", "edit");
        Assert.assertTrue(webTablesPage.isRegistrationFormPresent(), "Registration form not displayed");
        // Edit only age - clean single parameter call
        webTablesPage.editRegistrationForm(webTablesPage.getAgeInput(), "45");
        webTablesPage.submitForm();
        // Verify the change
        Assert.assertTrue(webTablesPage.isTableDisplayed(), "Table is not displayed");
        Assert.assertTrue(webTablesPage.searchTableByFirstName("Cierra"), "User is not present");

        logger.info("Edit multiple fields - age, salary, department");
        webTablesPage.clickFunctionByFirstName("Alden", "edit");
        // Edit multiple fields
        webTablesPage.editRegistrationForm(
                webTablesPage.getAgeInput(), "50",
                webTablesPage.getSalaryInput(), "15000",
                webTablesPage.getDepartmentInput(), "Engineering"
        );
        webTablesPage.submitForm();
        //Verify the change
        Assert.assertTrue(webTablesPage.isTableDisplayed(), "Table is not displayed");
        Assert.assertTrue(webTablesPage.searchTableByFirstName("Alden"), "User is not present");

        logger.info("Edit all fields");
        webTablesPage.clickFunctionByFirstName("Cierra", "edit");
        // Edit all fields
        webTablesPage.editRegistrationForm(
                webTablesPage.getFirstNameInput(), "John",
                webTablesPage.getLastNameInput(), "Smith",
                webTablesPage.getEmailInput(), "john.smith@example.com",
                webTablesPage.getAgeInput(), "35",
                webTablesPage.getSalaryInput(), "25000",
                webTablesPage.getDepartmentInput(), "IT"
        );
        webTablesPage.submitForm();
        // Verify the change
        Assert.assertTrue(webTablesPage.isTableDisplayed(), "Table is not displayed");
        Assert.assertTrue(webTablesPage.searchTableByFirstName("John"), "User is not present");
        Assert.assertFalse(webTablesPage.searchTableByFirstName("Cierra"), "User is present");
    }

    @Test(description = "Delete a record")
    public void testDeleteRecord() {
        logger.info("Starting test: testDeleteRecord");
        WebTablesPage webTablesPage = new WebTablesPage(driver);
        navigateTo("/webtables");
        Assert.assertTrue(webTablesPage.isAt(), "Not on web tables page");
        Assert.assertTrue(webTablesPage.isTableDisplayed(), "Table not displayed");
        // Delete a user
        webTablesPage.clickFunctionByFirstName("Cierra", "delete");
        Assert.assertFalse(webTablesPage.searchTableByFirstName("Cierra"), "User is present");
    }
}
