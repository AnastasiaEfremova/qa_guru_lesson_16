package tests.api;

import tests.models.getUsers.UsersResponse;

import static io.restassured.RestAssured.given;
import static tests.specs.BaseSpecification.requestSpecification;
import static tests.specs.BaseSpecification.responseSpecification;

public class UsersApiClient {

    public static UsersResponse getUsers(int page) {
        return given(requestSpecification)
                .basePath("/api/users")
                .queryParam("page", page)
                .when()
                .get()
                .then()
                .statusCode(200)
                .spec(responseSpecification)
                .extract().as(UsersResponse.class);
    }
}