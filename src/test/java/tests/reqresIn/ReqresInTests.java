package tests.reqresIn;

import io.qameta.allure.Owner;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tests.models.login.LoginRequest;
import tests.models.login.LoginResponse;
import tests.models.createUser.CreateUserRequest;
import tests.models.createUser.CreateUserResponse;
import tests.models.updateUser.UpdateUserRequest;
import tests.models.updateUser.UpdateUserResponse;
import tests.models.getUsers.UserResponse;
import tests.models.getUsers.UsersResponse;

import static io.qameta.allure.Allure.step;
import static org.junit.jupiter.api.Assertions.*;
import static tests.api.LoginApiClient.login;
import static tests.api.UpdateUserApiClient.updateUser;
import static tests.api.UserApiClient.getUser;
import static tests.api.UsersApiClient.getUsers;
import static tests.api.CreateUserApiClient.createUser;

public class ReqresInTests {

    @Test
    @DisplayName("Успешная авторизация")
    @Owner("Ефремова Анастасия")
    public void successLoginTest() {

        LoginRequest request = new LoginRequest("eve.holt@reqres.in", "cityslicka");

        LoginResponse response = step("Send login request", () -> login(request));

        step("Check login response", () -> assertEquals("QpwL5tke4Pnpja7X4", response.getToken()));
    }

    @Test
    @DisplayName("Получение списка всех зарегистрированных пользователей на 2 странице")
    @Owner("Ефремова Анастасия")
    public void successGetListUsersTest() {

        UsersResponse response = step("Send get users request", () -> getUsers(2));

        step("Check get list users response", () -> {
            assertEquals(2, response.getPage());
            assertEquals(6, response.getData().size());
        });
    }

    @Test
    @DisplayName("Получение информации по пользователю с id = 9")
    @Owner("Ефремова Анастасия")
    public void successGetUserByIdTest() {

        UserResponse response = step("Send get single user request", () -> getUser(9));

        step("check get single user response", () -> {
            assertEquals(9, response.getData().getId());
            assertEquals("tobias.funke@reqres.in", response.getData().getEmail());
            assertEquals("Tobias", response.getData().getFirstName());
            assertEquals("Funke", response.getData().getLastName());
            assertEquals("https://reqres.in/img/faces/9-image.jpg", response.getData().getAvatar());
        });
    }

    @Test
    @DisplayName("Создание и проверка нового пользователя")
    @Owner("Ефремова Анастасия")
    public void successPostNewUserTest() {

        CreateUserRequest userRequest = new CreateUserRequest("morpheus", "leader");

        CreateUserResponse response = step("Send request create user", () -> createUser(userRequest));

        step("check response create user", () -> {
            assertEquals("morpheus", response.getName());
            assertEquals("leader", response.getJob());
            assertTrue(response.getId().length() > 0);
            assertTrue(response.getCreatedAt().length() > 0);
        });
    }

    @Test
    @DisplayName("Редактирование пользователя с id=26")
    @Owner("Ефремова Анастасия")
    public void successUpdateUserTest() {

        UpdateUserRequest request = new UpdateUserRequest("morpheus5", "leader5");

        UpdateUserResponse response = step("send request update user", () -> updateUser(request, 26));

        step("check response update user", () -> {
            assertEquals("morpheus5", response.getName());
            assertEquals("leader5", response.getJob());
            assertNotNull(response.getUpdatedAt());
        });
    }

}
