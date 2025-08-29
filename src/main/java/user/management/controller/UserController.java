package user.management.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import user.management.controller.model.UserData;
import user.management.service.UserService;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/user_management")
@Slf4j
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/user")
    @ResponseStatus(code = HttpStatus.CREATED)
    public UserData createUser(@RequestBody UserData userData) {
        log.info("Creating user {}", userData);
        return userService.saveUser(userData);
    }

    @PutMapping("/user/{userId}")
    public UserData updateUser(@PathVariable Long userId,
                               @RequestBody UserData userData) {
        userData.setUserId(userId);
        log.info("Updating user {}", userData);
        return userService.saveUser(userData);
    }

    @GetMapping("/user/{userId}")
    public UserData retrieveUser(@PathVariable Long userId) {
        log.info("Retrieving user with ID={}", userId);
        return userService.retrieveUserById(userId);
    }

    @GetMapping("/user")
    public List<UserData> retrieveAllUsers() {
        log.info("Retrieving all users");
        return userService.retrieveAllUsers();
    }

    @DeleteMapping("/user/{userId}")
    public Map<String, String> deleteUser(@PathVariable Long userId) {
        log.info("Deleting user with ID={}", userId);
        userService.deleteUser(userId);
        return Map.of("message", "User with ID=" + userId + " was deleted successfully.");
    }
}
