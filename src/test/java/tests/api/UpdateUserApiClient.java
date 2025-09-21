package tests.api;

import tests.models.updateUser.UpdateUserRequest;
import tests.models.updateUser.UpdateUserResponse;

import static io.restassured.RestAssured.given;
import static tests.specs.BaseSpecification.requestSpecification;
import static tests.specs.BaseSpecification.responseSpecification;

public class UpdateUserApiClient {

    public static UpdateUserResponse updateUser(UpdateUserRequest userRequest, int id) {
        return given(requestSpecification)
                .basePath("/api/users/" + id)
                .body(userRequest)
                .when()
                .put()
                .then()
                .statusCode(200)
                .spec(responseSpecification)
                .extract().as(UpdateUserResponse.class);
    }
}
