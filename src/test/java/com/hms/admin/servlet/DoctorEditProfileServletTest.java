package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Doctor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DoctorEditProfileServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private DoctorDAO doctorDAO;

    @Mock
    private DBConnection dbConnection;

    @InjectMocks
    private DoctorEditProfileServlet servlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("fullName")).thenReturn("John Doe");
        when(request.getParameter("dateOfBirth")).thenReturn("1990-01-01");
        when(request.getParameter("qualification")).thenReturn("MD");
        when(request.getParameter("specialist")).thenReturn("Cardiology");
        when(request.getParameter("email")).thenReturn("john.doe@example.com");
        when(request.getParameter("phone")).thenReturn("1234567890");
        when(request.getParameter("doctorId")).thenReturn("1");
    }

    @Test
    public void testDoPost_SuccessfulUpdate() throws Exception {
        // Arrange
        Doctor doctor = new Doctor(1, "John Doe", "1990-01-01", "MD", "Cardiology", "john.doe@example.com", "1234567890", "");
        when(doctorDAO.editDoctorProfile(any(Doctor.class))).thenReturn(true);
        when(doctorDAO.getDoctorById(1)).thenReturn(doctor);

        // Act
        servlet.doPost(request, response);

        // Assert
        assertEquals("Doctor update Successfully", request.getSession().getAttribute("successMsgForD"));
        assertEquals(doctor, request.getSession().getAttribute("doctorObj"));
        assertEquals("doctor/edit_profile.jsp", response.sendRedirect());
    }

    @Test
    public void testDoPost_UnsuccessfulUpdate() throws Exception {
        // Arrange
        Doctor doctor = new Doctor(1, "John Doe", "1990-01-01", "MD", "Cardiology", "john.doe@example.com", "1234567890", "");
        when(doctorDAO.editDoctorProfile(any(Doctor.class))).thenReturn(false);

        // Act
        servlet.doPost(request, response);

        // Assert
        assertEquals("Something went wrong on server!", request.getSession().getAttribute("errorMsgForD"));
        assertEquals("doctor/edit_profile.jsp", response.sendRedirect());
    }

    @Test
    public void testDoPost_NullDoctorId() throws Exception {
        // Arrange
        when(request.getParameter("doctorId")).thenReturn(null);

        // Act and Assert
        assertThrows(NumberFormatException.class, () -> servlet.doPost(request, response));
    }

    @Test
    public void testDoPost_EmptyDoctorId() throws Exception {
        // Arrange
        when(request.getParameter("doctorId")).thenReturn("");

        // Act and Assert
        assertThrows(NumberFormatException.class, () -> servlet.doPost(request, response));
    }

    @Test
    public void testDoPost_NullDoctorName() throws Exception {
        // Arrange
        when(request.getParameter("fullName")).thenReturn(null);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> servlet.doPost(request, response));
    }

    @Test
    public void testDoPost_EmptyDoctorName() throws Exception {
        // Arrange
        when(request.getParameter("fullName")).thenReturn("");

        // Act and Assert
        assertThrows(NullPointerException.class, () -> servlet.doPost(request, response));
    }
}