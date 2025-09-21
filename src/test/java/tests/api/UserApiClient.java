package tests.api;

import tests.models.getUsers.UserResponse;

import static io.restassured.RestAssured.given;
import static tests.specs.BaseSpecification.requestSpecification;
import static tests.specs.BaseSpecification.responseSpecification;

public class UserApiClient {

    public static UserResponse getUser(int id) {
        return given(requestSpecification)
                .basePath("/api/users/" + id)
                .when()
                .get()
                .then()
                .statusCode(200)
                .spec(responseSpecification)
                .extract().as(UserResponse.class);
    }
}
