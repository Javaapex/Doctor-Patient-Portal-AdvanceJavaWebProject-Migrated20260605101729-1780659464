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

import java.util.Date;

@ExtendWith(MockitoExtension.class)
public class DoctorTest {

    @Mock
    private Doctor doctor;

    @InjectMocks
    private Doctor doctorInstance;

    @BeforeEach
    public void setup() {
        doctorInstance = new Doctor();
    }

    @Test
    public void testConstructor_NoArgs_ThrowsException() {
        assertThrows(NullPointerException.class, () -> new Doctor());
    }

    @Test
    public void testConstructor_AllArgs() {
        String fullName = "John Doe";
        String dateOfBirth = "1990-01-01";
        String qualification = "MD";
        String specialist = "Cardiologist";
        String email = "john.doe@example.com";
        String phone = "1234567890";
        String password = "password123";

        Doctor doctor = new Doctor(fullName, dateOfBirth, qualification, specialist, email, phone, password);
        assertEquals(fullName, doctor.getFullName());
        assertEquals(dateOfBirth, doctor.getDateOfBirth());
        assertEquals(qualification, doctor.getQualification());
        assertEquals(specialist, doctor.getSpecialist());
        assertEquals(email, doctor.getEmail());
        assertEquals(phone, doctor.getPhone());
        assertEquals(password, doctor.getPassword());
    }

    @Test
    public void testConstructor_IdArgs() {
        int id = 1;
        String fullName = "John Doe";
        String dateOfBirth = "1990-01-01";
        String qualification = "MD";
        String specialist = "Cardiologist";
        String email = "john.doe@example.com";
        String phone = "1234567890";
        String password = "password123";

        Doctor doctor = new Doctor(id, fullName, dateOfBirth, qualification, specialist, email, phone, password);
        assertEquals(id, doctor.getId());
        assertEquals(fullName, doctor.getFullName());
        assertEquals(dateOfBirth, doctor.getDateOfBirth());
        assertEquals(qualification, doctor.getQualification());
        assertEquals(specialist, doctor.getSpecialist());
        assertEquals(email, doctor.getEmail());
        assertEquals(phone, doctor.getPhone());
        assertEquals(password, doctor.getPassword());
    }

    @Test
    public void testGetId() {
        int id = 1;
        Doctor doctor = new Doctor(id, "John Doe", "1990-01-01", "MD", "Cardiologist", "john.doe@example.com", "1234567890", "password123");
        assertEquals(id, doctor.getId());
    }

    @Test
    public void testSetId() {
        int id = 1;
        Doctor doctor = new Doctor();
        doctor.setId(id);
        assertEquals(id, doctor.getId());
    }

    @Test
    public void testGetFullName() {
        String fullName = "John Doe";
        Doctor doctor = new Doctor(1, fullName, "1990-01-01", "MD", "Cardiologist", "john.doe@example.com", "1234567890", "password123");
        assertEquals(fullName, doctor.getFullName());
    }

    @Test
    public void testSetFullName() {
        String fullName = "John Doe";
        Doctor doctor = new Doctor();
        doctor.setFullName(fullName);
        assertEquals(fullName, doctor.getFullName());
    }

    @Test
    public void testGetDateOfBirth() {
        String dateOfBirth = "1990-01-01";
        Doctor doctor = new Doctor(1, "John Doe", dateOfBirth, "MD", "Cardiologist", "john.doe@example.com", "1234567890", "password123");
        assertEquals(dateOfBirth, doctor.getDateOfBirth());
    }

    @Test
    public void testSetDateOfBirth() {
        String dateOfBirth = "1990-01-01";
        Doctor doctor = new Doctor();
        doctor.setDateOfBirth(dateOfBirth);
        assertEquals(dateOfBirth, doctor.getDateOfBirth());
    }

    @Test
    public void testGetQualification() {
        String qualification = "MD";
        Doctor doctor = new Doctor(1, "John Doe", "1990-01-01", qualification, "Cardiologist", "john.doe@example.com", "1234567890", "password123");
        assertEquals(qualification, doctor.getQualification());
    }

    @Test
    public void testSetQualification() {
        String qualification = "MD";
        Doctor doctor = new Doctor();
        doctor.setQualification(qualification);
        assertEquals(qualification, doctor.getQualification());
    }

    @Test
    public void testGetSpecialist() {
        String specialist = "Cardiologist";
        Doctor doctor = new Doctor(1, "John Doe", "1990-01-01", "MD", specialist, "john.doe@example.com", "1234567890", "password123");
        assertEquals(specialist, doctor.getSpecialist());
    }

    @Test
    public void testSetSpecialist() {
        String specialist = "Cardiologist";
        Doctor doctor = new Doctor();
        doctor.setSpecialist(specialist);
        assertEquals(specialist, doctor.getSpecialist());
    }

    @Test
    public void testGetEmail() {
        String email = "john.doe@example.com";
        Doctor doctor = new Doctor(1, "John Doe", "1990-01-01", "MD", "Cardiologist", email, "1234567890", "password123");
        assertEquals(email, doctor.getEmail());
    }

    @Test
    public void testSetEmail() {
        String email = "john.doe@example.com";
        Doctor doctor = new Doctor();
        doctor.setEmail(email);
        assertEquals(email, doctor.getEmail());
    }

    @Test
    public void testGetPhone() {
        String phone = "1234567890";
        Doctor doctor = new Doctor(1, "John Doe", "1990-01-01", "MD", "Cardiologist", "john.doe@example.com", phone, "password123");
        assertEquals(phone, doctor.getPhone());
    }

    @Test
    public void testSetPhone() {
        String phone = "1234567890";
        Doctor doctor = new Doctor();
        doctor.setPhone(phone);
        assertEquals(phone, doctor.getPhone());
    }

    @Test
    public void testGetPassword() {
        String password = "password123";
        Doctor doctor = new Doctor(1, "John Doe", "1990-01-01", "MD", "Cardiologist", "john.doe@example.com", "1234567890", password);
        assertEquals(password, doctor.getPassword());
    }

    @Test
    public void testSetPassword() {
        String password = "password123";
        Doctor doctor = new Doctor();
        doctor.setPassword(password);
        assertEquals(password, doctor.getPassword());
    }
}