package User.Service.Task_18.controller;

import User.Service.Task_18.dto.UserDTO;
import User.Service.Task_18.entity.User;
import User.Service.Task_18.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserRepository userRepository;

    @GetMapping("/{id}")
    public UserDTO getUserById(@PathVariable Long id) {
        User user = userRepository.findById(id).orElseThrow();
        return new UserDTO(user.getId(), user.getName(), user.getEmail());
    }
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }

}

