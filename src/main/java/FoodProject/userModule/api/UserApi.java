package FoodProject.userModule.api;


import FoodProject.userModule.dto.RegisterRequest;

public interface UserApi {

    UserDto register(RegisterRequest request);
    UserDto getUserById(Long id);
    UserDto getUserByEmail(String email);
}
