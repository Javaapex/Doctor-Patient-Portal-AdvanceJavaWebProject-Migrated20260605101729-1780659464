package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.admin.model.Log;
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
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AdminLogoutServletTest {

    @Mock
    private HttpServletRequest req;

    @Mock
    private HttpServletResponse resp;

    @InjectMocks
    private AdminLogoutServlet servlet;

    @BeforeEach
    void setup() {
        when(req.getSession()).thenReturn(mock(HttpSession.class));
    }

    @Test
    void testDoGet_SessionNotNull() throws ServletException, IOException {
        // Arrange
        when(req.getSession()).thenReturn(mock(HttpSession.class));
        when(req.getSession().getAttribute("adminObj")).thenReturn("adminObj");
        when(resp.sendRedirect(anyString())).thenReturn(null);

        // Act
        servlet.doGet(req, resp);

        // Assert
        verify(req.getSession()).removeAttribute("adminObj");
        verify(req.getSession()).setAttribute("successMsg", "Admin Logout Successfully");
        verify(resp).sendRedirect("admin_login.jsp");
    }

    @Test
    void testDoGet_SessionNull() throws ServletException, IOException {
        // Arrange
        when(req.getSession()).thenReturn(null);
        when(resp.sendRedirect(anyString())).thenReturn(null);

        // Act
        servlet.doGet(req, resp);

        // Assert
        verify(req.getSession(), never()).removeAttribute(anyString());
        verify(req.getSession(), never()).setAttribute(anyString(), anyString());
        verify(resp).sendRedirect("admin_login.jsp");
    }

    @Test
    void testDoGet_IOException() throws ServletException {
        // Arrange
        when(req.getSession()).thenThrow(IOException.class);

        // Act and Assert
        assertThrows(IOException.class, () -> servlet.doGet(req, resp));
    }

    @Test
    void testDoGet_ServletException() throws IOException {
        // Arrange
        when(req.getSession()).thenReturn(mock(HttpSession.class));
        when(req.getSession().getAttribute("adminObj")).thenReturn("adminObj");
        doThrow(ServletException.class).when(resp).sendRedirect(anyString());

        // Act and Assert
        assertThrows(ServletException.class, () -> servlet.doGet(req, resp));
    }
}