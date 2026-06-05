package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SpecialistTest {

    @Mock
    private Specialist specialist;

    @InjectMocks
    private Specialist specialistInject;

    @BeforeEach
    void setup() {
        specialistInject = new Specialist();
    }

    @Test
    void testConstructorWithIdAndName() {
        specialistInject = new Specialist(1, "John Doe");
        assertEquals(1, specialistInject.getId());
        assertEquals("John Doe", specialistInject.getSpecialistName());
    }

    @Test
    void testConstructorWithIdAndNullName() {
        specialistInject = new Specialist(1, null);
        assertEquals(1, specialistInject.getId());
        assertEquals(null, specialistInject.getSpecialistName());
    }

    @Test
    void testConstructorWithNullIdAndName() {
        specialistInject = new Specialist(null, "John Doe");
        assertEquals(null, specialistInject.getId());
        assertEquals("John Doe", specialistInject.getSpecialistName());
    }

    @Test
    void testConstructorWithNullIdAndNullName() {
        specialistInject = new Specialist(null, null);
        assertEquals(null, specialistInject.getId());
        assertEquals(null, specialistInject.getSpecialistName());
    }

    @Test
    void testGetId() {
        specialistInject = new Specialist(1, "John Doe");
        assertEquals(1, specialistInject.getId());
    }

    @Test
    void testGetIdWithNullSpecialist() {
        assertThrows(NullPointerException.class, () -> specialist.getId());
    }

    @Test
    void testSetId() {
        specialistInject = new Specialist(1, "John Doe");
        specialistInject.setId(2);
        assertEquals(2, specialistInject.getId());
    }

    @Test
    void testSetIdWithNullSpecialist() {
        assertThrows(NullPointerException.class, () -> specialist.setId(2));
    }

    @Test
    void testGetSpecialistName() {
        specialistInject = new Specialist(1, "John Doe");
        assertEquals("John Doe", specialistInject.getSpecialistName());
    }

    @Test
    void testGetSpecialistNameWithNullSpecialist() {
        assertThrows(NullPointerException.class, () -> specialist.getSpecialistName());
    }

    @Test
    void testSetSpecialistName() {
        specialistInject = new Specialist(1, "John Doe");
        specialistInject.setSpecialistName("Jane Doe");
        assertEquals("Jane Doe", specialistInject.getSpecialistName());
    }

    @Test
    void testSetSpecialistNameWithNullSpecialist() {
        assertThrows(NullPointerException.class, () -> specialist.setSpecialistName("Jane Doe"));
    }
}