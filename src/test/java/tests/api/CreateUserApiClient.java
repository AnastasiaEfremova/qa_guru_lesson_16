package tests.api;

import tests.models.createUser.CreateUserRequest;
import tests.models.createUser.CreateUserResponse;

import static io.restassured.RestAssured.given;
import static tests.specs.BaseSpecification.requestSpecification;
import static tests.specs.BaseSpecification.responseSpecification;

public class CreateUserApiClient {

    public static CreateUserResponse createUser(CreateUserRequest userRequest) {
        return given(requestSpecification)
                .basePath("/api/users")
                .body(userRequest)
                .when()
                .post()
                .then()
                .statusCode(201)
                .spec(responseSpecification)
                .extract().as(CreateUserResponse.class);
    }
}
