package tests.models.getUsers;

import lombok.Data;
import tests.models.Support;
import tests.models.UsersData;

@Data
public class UserResponse {

    UsersData data;
    Support support;
}
