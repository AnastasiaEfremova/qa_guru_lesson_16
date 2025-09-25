package tests.api;

import tests.models.createUser.CreateUserRequest;
import tests.models.createUser.CreateUserResponse;
import tests.models.getUsers.UserResponse;
import tests.models.getUsers.UsersResponse;
import tests.models.login.LoginRequest;
import tests.models.login.LoginResponse;
import tests.models.updateUser.UpdateUserRequest;
import tests.models.updateUser.UpdateUserResponse;

import static io.restassured.RestAssured.given;
import static tests.specs.BaseSpecification.requestSpecification;
import static tests.specs.BaseSpecification.successResponseSpec;
import static tests.specs.BaseSpecification.createdResponseSpec;

public class UsersApiClient {

    public static UsersResponse getUsers(int page) {
        return given(requestSpecification)
                .basePath("/api/users")
                .queryParam("page", page)
                .when()
                .get()
                .then()
                .spec(successResponseSpec)
                .extract().as(UsersResponse.class);
    }

    public static UserResponse getUser(int id) {
        return given(requestSpecification)
                .basePath("/api/users/" + id)
                .when()
                .get()
                .then()
                .spec(successResponseSpec)
                .extract().as(UserResponse.class);
    }

    public static UpdateUserResponse updateUser(UpdateUserRequest userRequest, int id) {
        return given(requestSpecification)
                .basePath("/api/users/" + id)
                .body(userRequest)
                .when()
                .put()
                .then()
                .spec(successResponseSpec)
                .extract().as(UpdateUserResponse.class);
    }

    public static LoginResponse login(LoginRequest loginBody) {
        return given(requestSpecification)
                .basePath("/api/login")
                .body(loginBody)
                .when()
                .post()
                .then()
                .spec(successResponseSpec)
                .extract().as(LoginResponse.class);
    }

    public static CreateUserResponse createUser(CreateUserRequest userRequest) {
        return given(requestSpecification)
                .basePath("/api/users")
                .body(userRequest)
                .when()
                .post()
                .then()
                .spec(createdResponseSpec)
                .extract().as(CreateUserResponse.class);
    }
}