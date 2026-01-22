package com.automation.api.tests;

import com.automation.api.base.ApiTestBase;

import com.automation.api.models.AddBookRequest;
import com.automation.api.models.ISBN;
import com.automation.api.models.ReplaceBookRequest;
import com.automation.api.models.User;
import com.automation.api.utils.ApiHelper;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.Arrays;

public class BookStoreApiTest extends ApiTestBase {

    @Test(description = "Book manipulation")
    public void bookManipulationTest() {

        logger.debug("Prepare the test user");
        String username = "TestBookApi_" + ApiHelper.randomString(4);
        String password = "ApiBookTest@Capcade6";
        User owner = new User(username, password);
        Response user = restClient.post("/Account/v1/User", owner);
        ApiHelper.validateStatusCode(user, 201);
        String userID = user.as(User.class).getId();

        logger.debug("Generate token");
        Response jwt = restClient.post("/Account/v1/GenerateToken", owner);
        ApiHelper.validateStatusCode(jwt, 200);
        String token = ApiHelper.extractFieldAsString(jwt, "token");

        logger.debug("Fetch all books");
        Response fetchAllBooks = restClient.get("/BookStore/v1/Books");
        ApiHelper.validateStatusCode(fetchAllBooks, 200);

        logger.debug("Add the new book");
        AddBookRequest addBookBody = new AddBookRequest();
        addBookBody.setUserId(userID);
        addBookBody.setCollectionOfIsbns(Arrays.asList(
            new ISBN("9781449337711"),
            new ISBN("9781593275846")
        ));
        Response addBook = restClient
            .setAuthToken(token)
            .post("/BookStore/v1/Books", addBookBody);
        ApiHelper.validateStatusCode(addBook, 201);
        ApiHelper.validateArraySize(addBook, "books" , 2);

        logger.debug("Fetch user books");
        Response fetchUserBooks = restClient
            .reset()
            .setAuthToken(token)
            .get("/Account/v1/User/" + userID);
        ApiHelper.validateStatusCode(fetchUserBooks, 200);
        ApiHelper.validateFieldExists(fetchUserBooks, "books");

        logger.debug("Fetch the new book");
        Response fetchTheBook = restClient
                .reset()
                .setAuthToken(token)
                .addQueryParam("ISBN", "9781449337711")
                .get("/BookStore/v1/Book");
        ApiHelper.validateStatusCode(fetchTheBook, 200);

        logger.debug("Replace the book");
        ReplaceBookRequest replaceBookBody = new ReplaceBookRequest();
        replaceBookBody.setUserId(userID);
        replaceBookBody.setIsbn("9781449331818");
        Response editTheBook = restClient
                .reset()
                .setAuthToken(token)
                .put("/BookStore/v1/Books/9781449337711", replaceBookBody);
        ApiHelper.validateStatusCode(editTheBook, 200);
        ApiHelper.validateArraySize(addBook, "books" , 2);

        logger.debug("Delete the book");
        ReplaceBookRequest deleteBookBody = new ReplaceBookRequest();
        deleteBookBody.setUserId(userID);
        deleteBookBody.setIsbn("9781593275846");
        Response deleteBook = restClient
                .reset()
                .setAuthToken(token)
                .delete("/BookStore/v1/Book", deleteBookBody);
        ApiHelper.validateStatusCode(deleteBook, 204);
        // Validate the deletion
        Response fetchBooks = restClient
                .reset()
                .setAuthToken(token)
                .get("/Account/v1/User/" + userID);
        ApiHelper.validateStatusCode(fetchBooks, 200);
        ApiHelper.validateArraySize(fetchBooks, "books" , 1);
    }
}
