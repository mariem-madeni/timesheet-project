package tn.esprit.spring.services;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import tn.esprit.spring.entities.Role;
import tn.esprit.spring.entities.User;
import tn.esprit.spring.repository.UserRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceImplTest {

    private UserRepository userRepository;
    private UserServiceImpl userService;
    private User user;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        userService = new UserServiceImpl(userRepository);

        user = new User(
                1L,
                "Mariem",
                "Madeni",
                new Date(),
                Role.TECHNICIEN
        );
    }

    @Test
    void testRetrieveAllUsers() {
        when(userRepository.findAll())
                .thenReturn(Arrays.asList(user));

        List<User> result = userService.retrieveAllUsers();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(user, result.get(0));

        verify(userRepository).findAll();
    }

    @Test
    void testAddUser() {
        when(userRepository.save(user))
                .thenReturn(user);

        User result = userService.addUser(user);

        assertNotNull(result);
        assertEquals(user, result);

        verify(userRepository).save(user);
    }

    @Test
    void testUpdateUser() {
        user.setLastName("Updated");

        when(userRepository.save(user))
                .thenReturn(user);

        User result = userService.updateUser(user);

        assertNotNull(result);
        assertEquals("Updated-v1", result.getLastName());

        verify(userRepository).save(user);
    }

    @Test
    void testDeleteUser() {
        userService.deleteUser("1");

        verify(userRepository).deleteById(1L);
    }

    @Test
    void testRetrieveUser() {
        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        User result = userService.retrieveUser("1");

        assertNotNull(result);
        assertEquals(user, result);

        verify(userRepository).findById(1L);
    }

    @Test
    void testRetrieveUserNotFound() {
        when(userRepository.findById(99L))
                .thenReturn(Optional.empty());

        User result = userService.retrieveUser("99");

        assertNull(result);

        verify(userRepository).findById(99L);
    }

    @Test
    void testAddUserException() {
        when(userRepository.save(user))
                .thenThrow(new RuntimeException("Database error"));

        User result = userService.addUser(user);

        assertNull(result);

        verify(userRepository).save(user);
    }

    @Test
    void testUpdateUserException() {
        when(userRepository.save(user))
                .thenThrow(new RuntimeException("Update error"));

        User result = userService.updateUser(user);

        assertNull(result);

        verify(userRepository).save(user);
    }

    @Test
    void testDeleteUserException() {
        doThrow(new RuntimeException("Delete error"))
                .when(userRepository).deleteById(1L);

        assertDoesNotThrow(() -> userService.deleteUser("1"));

        verify(userRepository).deleteById(1L);
    }

    @Test
    void testRetrieveUserInvalidId() {
        User result = userService.retrieveUser("invalid");

        assertNull(result);

        verifyNoInteractions(userRepository);
    }
}
