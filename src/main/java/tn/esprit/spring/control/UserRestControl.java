package tn.esprit.spring.control;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import tn.esprit.spring.dto.UserDTO;
import tn.esprit.spring.entities.User;
import tn.esprit.spring.entities.Role;
import tn.esprit.spring.services.IUserService;

@RestController
@RequestMapping("/user")
public class UserRestControl {

    private final IUserService userService;

    public UserRestControl(IUserService userService) {
        this.userService = userService;
    }

    @GetMapping("/retrieve-all-users")
    public List<User> retrieveAllUsers() {
        return userService.retrieveAllUsers();
    }

    @GetMapping("/retrieve-user/{user-id}")
    public User retrieveUser(
            @PathVariable("user-id") String userId) {

        return userService.retrieveUser(userId);
    }

    @PostMapping("/add-user")
    public User addUser(@RequestBody UserDTO dto) {

        User user = new User(
                dto.getFirstName(),
                dto.getLastName(),
                dto.getDateNaissance(),
                Role.TECHNICIEN
        );

        return userService.addUser(user);
    }

    @DeleteMapping("/remove-user/{user-id}")
    public void removeUser(
            @PathVariable("user-id") String userId) {

        userService.deleteUser(userId);
    }

    @PutMapping("/modify-user")
    public User updateUser(@RequestBody UserDTO dto) {

        if (dto.getId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "User ID is required"
            );
        }

        User existingUser = userService.retrieveUser(
                dto.getId().toString()
        );

        if (existingUser == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found"
            );
        }

        User user = new User(
                dto.getId(),
                dto.getFirstName(),
                dto.getLastName(),
                dto.getDateNaissance(),
                existingUser.getRole()
        );

        return userService.updateUser(user);
    }
}
