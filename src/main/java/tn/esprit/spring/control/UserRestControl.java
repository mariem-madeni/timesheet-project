package tn.esprit.spring.control;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import tn.esprit.spring.entities.User;
import tn.esprit.spring.services.IUserService;

@RestController
@RequestMapping("/user")
public class UserRestControl {

    private final IUserService userService;

    public UserRestControl(IUserService userService) {
        this.userService = userService;
    }

    // Retrieve all users
    @GetMapping("/retrieve-all-users")
    public List<User> retrieveAllUsers() {
        return userService.retrieveAllUsers();
    }

    // Retrieve user by ID
    @GetMapping("/retrieve-user/{user-id}")
    public User retrieveUser(@PathVariable("user-id") String userId) {
        return userService.retrieveUser(userId);
    }

    // Ajouter User
    @PostMapping("/add-user")
    public User addUser(@RequestBody User u) {
        User user = userService.addUser(u);
        return user;
    }

    // Supprimer User
    @DeleteMapping("/remove-user/{user-id}")
    public void removeUser(@PathVariable("user-id") String userId) {
        userService.deleteUser(userId);
    }

    // Modifier User
    @PutMapping("/modify-user")
    public User updateUser(@RequestBody User user) {
        return userService.updateUser(user);
    }
}
