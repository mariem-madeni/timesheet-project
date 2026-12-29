package tn.esprit.spring.control;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import tn.esprit.spring.dto.UserDTO;
import tn.esprit.spring.entities.Role;
import tn.esprit.spring.entities.User;
import tn.esprit.spring.services.IUserService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserRestControlTest {

    private IUserService userService;
    private UserRestControl controller;
    private User user;
    private UserDTO dto;

    @BeforeEach
    void setUp() {

        userService = mock(IUserService.class);
        controller = new UserRestControl(userService);

        user = new User(
                1L,
                "Mariem",
                "Madeni",
                new Date(),
                Role.TECHNICIEN
        );

        dto = new UserDTO();
        dto.setId(1L);
        dto.setFirstName("Mariem");
        dto.setLastName("Madeni");
        dto.setDateNaissance(new Date());
    }

    @Test
    void testRetrieveAllUsers() {

        when(userService.retrieveAllUsers())
                .thenReturn(Arrays.asList(user));

        List<User> result = controller.retrieveAllUsers();

        assertEquals(1, result.size());
        assertEquals(user, result.get(0));

        verify(userService).retrieveAllUsers();
    }

    @Test
    void testRetrieveUser() {

        when(userService.retrieveUser("1"))
                .thenReturn(user);

        User result = controller.retrieveUser("1");

        assertEquals(user, result);

        verify(userService).retrieveUser("1");
    }

    @Test
    void testAddUser() {

        when(userService.addUser(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        User result = controller.addUser(dto);

        assertNotNull(result);
        assertNull(result.getId());
        assertEquals("Madeni-v1", result.getLastName());
        assertEquals(Role.TECHNICIEN, result.getRole());
        assertEquals(dto.getDateNaissance(), result.getDateNaissance());

        verify(userService).addUser(any(User.class));
    }

    @Test
    void testRemoveUser() {

        controller.removeUser("1");

        verify(userService).deleteUser("1");
    }

    @Test
    void testUpdateUser() {

        user.setRole(Role.INGENIEUR);

        when(userService.retrieveUser("1"))
                .thenReturn(user);

        when(userService.updateUser(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        User result = controller.updateUser(dto);

        assertNotNull(result);
        assertEquals(Long.valueOf(1L), result.getId());
        assertEquals("Madeni-v1", result.getLastName());
        assertEquals(Role.INGENIEUR, result.getRole());
        assertEquals(dto.getDateNaissance(), result.getDateNaissance());

        verify(userService).updateUser(any(User.class));
    }

    @Test
    void testUpdateUserWithoutId() {

        dto.setId(null);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> controller.updateUser(dto)
        );

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatus());

        verifyNoInteractions(userService);
    }

    @Test
    void testUpdateUserNotFound() {

        when(userService.retrieveUser("1"))
                .thenReturn(null);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> controller.updateUser(dto)
        );

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());

        verify(userService, never()).updateUser(any(User.class));
    }
}
