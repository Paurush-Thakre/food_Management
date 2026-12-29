package FoodProject.userModule.service;

import FoodProject.userModule.api.UserApi;
import FoodProject.userModule.api.UserDto;
import FoodProject.userModule.dto.RegisterRequest;
import FoodProject.userModule.entity.User;
import FoodProject.userModule.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.Optional;
@Service
public class UserServiceImpl implements UserApi {
    @Autowired
    public UserRepository userRepository;
    @Autowired
    private PasswordEncoder encoder;
    @Override
    @Transactional
    public UserDto register(RegisterRequest request) {
       if(userRepository.existsByEmail(request.getEmail().toLowerCase())){
         throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already registerd");
        }
        User user = new User();
        user.setEmail(request.getEmail());
        user.setName(request.getName());
        user.setPassword(encoder.encode(request.getPassword()));
        user.setPhone(request.getPhone());
        User saved = userRepository.save(user);
        return new UserDto(saved.getId(),saved.getName(),saved.getEmail(),saved.getPhone(),saved.getRole());
    }
    @Override
    public UserDto getUserById(Long id) {
          Optional<User> optionalUser = userRepository.findById(id);

          User user = optionalUser.orElseThrow(() ->
                  new ResponseStatusException(
                          HttpStatus.NOT_FOUND,"user not found"));

              return new UserDto(
                      user.getId(),
                      user.getName(),
                      user.getEmail(),
                      user.getPhone(),
                      user.getRole()
              );
    }
    @Override
    public UserDto getUserByEmail(String email) {

        Optional<User> optionalUser = userRepository.findByEmail(email.toLowerCase());

        User user = optionalUser.orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        return new UserDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getRole()
        );
    }
}
