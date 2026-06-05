package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AppointmentDAOTest {

    @Mock
    private Connection conn;

    @Mock
    private PreparedStatement pstmt;

    @Mock
    private ResultSet resultSet;

    @InjectMocks
    private AppointmentDAO appointmentDAO;

    @BeforeEach
    void setup() throws SQLException {
        when(conn.prepareStatement(anyString())).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(resultSet);
        when(resultSet.next()).thenReturn(true).thenReturn(false);
    }

    @Test
    void testAddAppointment() {
        Appointment appointment = new Appointment();
        appointment.setUserId(1);
        appointment.setFullName("John Doe");
        appointment.setGender("Male");
        appointment.setAge("30");
        appointment.setAppointmentDate("2022-01-01");
        appointment.setEmail("john.doe@example.com");
        appointment.setPhone("1234567890");
        appointment.setDiseases("Disease 1");
        appointment.setDoctorId(1);
        appointment.setAddress("Address 1");
        appointment.setStatus("Status 1");

        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getInt(2)).thenReturn(1);
        when(resultSet.getString(3)).thenReturn("John Doe");
        when(resultSet.getString(4)).thenReturn("Male");
        when(resultSet.getString(5)).thenReturn("30");
        when(resultSet.getString(6)).thenReturn("2022-01-01");
        when(resultSet.getString(7)).thenReturn("john.doe@example.com");
        when(resultSet.getString(8)).thenReturn("1234567890");
        when(resultSet.getString(9)).thenReturn("Disease 1");
        when(resultSet.getInt(10)).thenReturn(1);
        when(resultSet.getString(11)).thenReturn("Address 1");
        when(resultSet.getString(12)).thenReturn("Status 1");

        boolean result = appointmentDAO.addAppointment(appointment);
        assertEquals(true, result);
        verify(pstmt, times(1)).executeUpdate();
    }

    @Test
    void testAddAppointmentNullAppointment() {
        assertThrows(NullPointerException.class, () -> appointmentDAO.addAppointment(null));
    }

    @Test
    void testGetAllAppointmentByLoginUser() {
        List<Appointment> appointments = appointmentDAO.getAllAppointmentByLoginUser(1);
        assertEquals(1, appointments.size());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    void testGetAllAppointmentByLoginUserEmptyList() {
        when(resultSet.next()).thenReturn(false);
        List<Appointment> appointments = appointmentDAO.getAllAppointmentByLoginUser(1);
        assertEquals(0, appointments.size());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    void testGetAllAppointmentByLoginDoctor() {
        List<Appointment> appointments = appointmentDAO.getAllAppointmentByLoginDoctor(1);
        assertEquals(1, appointments.size());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    void testGetAllAppointmentByLoginDoctorEmptyList() {
        when(resultSet.next()).thenReturn(false);
        List<Appointment> appointments = appointmentDAO.getAllAppointmentByLoginDoctor(1);
        assertEquals(0, appointments.size());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    void testGetAppointmentById() {
        Appointment appointment = appointmentDAO.getAppointmentById(1);
        assertEquals(1, appointment.getId());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    void testGetAppointmentByIdNull() {
        when(resultSet.next()).thenReturn(false);
        Appointment appointment = appointmentDAO.getAppointmentById(1);
        assertEquals(null, appointment);
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    void testUpdateDrAppointmentCommentStatus() {
        boolean result = appointmentDAO.updateDrAppointmentCommentStatus(1, 1, "Comment 1");
        assertEquals(true, result);
        verify(pstmt, times(1)).executeUpdate();
    }

    @Test
    void testUpdateDrAppointmentCommentStatusNull() {
        assertThrows(NullPointerException.class, () -> appointmentDAO.updateDrAppointmentCommentStatus(null, 1, "Comment 1"));
    }

    @Test
    void testGetAllAppointment() {
        List<Appointment> appointments = appointmentDAO.getAllAppointment();
        assertEquals(1, appointments.size());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    void testGetAllAppointmentEmptyList() {
        when(resultSet.next()).thenReturn(false);
        List<Appointment> appointments = appointmentDAO.getAllAppointment();
        assertEquals(0, appointments.size());
        verify(pstmt, times(1)).executeQuery();
    }
}