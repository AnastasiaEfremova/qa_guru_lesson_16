package tests.api;

import tests.models.login.LoginRequest;
import tests.models.login.LoginResponse;

import static io.restassured.RestAssured.given;
import static tests.specs.BaseSpecification.requestSpecification;
import static tests.specs.BaseSpecification.responseSpecification;

public class LoginApiClient {

    public static LoginResponse login(LoginRequest loginBody) {
        return given(requestSpecification)
                .basePath("/api/login")
                .body(loginBody)
                .when()
                .post()
                .then()
                .statusCode(200)
                .spec(responseSpecification)
                .extract().as(LoginResponse.class);
    }
}