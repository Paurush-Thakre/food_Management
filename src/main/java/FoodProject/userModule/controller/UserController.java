package FoodProject.userModule.controller;

import FoodProject.userModule.api.UserApi;
import FoodProject.userModule.api.UserDto;
import FoodProject.userModule.dto.AuthResponse;
import FoodProject.userModule.dto.LoginRequest;
import FoodProject.userModule.dto.RegisterRequest;
import FoodProject.userModule.service.AuthService;
import FoodProject.userModule.service.UserServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    public UserServiceImpl userServiceImpl;
    @Autowired
    private AuthService authService;
    @Autowired
    private UserApi userApi;

    @PostMapping("/register")
    public ResponseEntity<UserDto>  register(@Valid @RequestBody RegisterRequest req){
           UserDto userDto = userServiceImpl.register(req);
           return new ResponseEntity<>(userDto,HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id){
        UserDto userdto = userServiceImpl.getUserById(id);
        return ResponseEntity.ok(userdto);

    }
    @GetMapping("/email")
    public ResponseEntity<UserDto> getUserByEmail(@RequestParam String email){
        UserDto userDto = userServiceImpl.getUserByEmail(email);
        return ResponseEntity.ok(userDto);
    }
    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest req) {
        return authService.login(req);
    }
    @GetMapping("/me")
    public UserDto me(Authentication auth) {
        return userApi.getUserByEmail(auth.getName());
    }
}
