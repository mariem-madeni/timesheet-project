package tn.esprit.spring.dto;

import java.util.Date;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserDTOTest {

    @Test
    void testUserDTOGettersAndSetters() {

        UserDTO dto = new UserDTO();
        Date date = new Date();

        dto.setId(1L);
        dto.setFirstName("Mariem");
        dto.setLastName("Madeni");
        dto.setDateNaissance(date);

        assertEquals(Long.valueOf(1L), dto.getId());
        assertEquals("Mariem", dto.getFirstName());
        assertEquals("Madeni", dto.getLastName());
        assertEquals(date, dto.getDateNaissance());
    }

    @Test
    void testDefaultConstructor() {

        UserDTO dto = new UserDTO();

        assertNull(dto.getId());
        assertNull(dto.getFirstName());
        assertNull(dto.getLastName());
        assertNull(dto.getDateNaissance());
    }
}
