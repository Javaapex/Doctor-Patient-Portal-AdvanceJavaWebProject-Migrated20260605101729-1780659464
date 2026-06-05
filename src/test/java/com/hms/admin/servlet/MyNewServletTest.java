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
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class MyNewServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private MyNewServlet servlet;

    @BeforeEach
    public void setup() {
        when(request.getContextPath()).thenReturn("/context-path");
    }

    @Test
    public void testDoGet_ContextPathReturned() throws ServletException, IOException {
        servlet.doGet(request, response);
        assertEquals("/context-path", response.getWriter().toString());
    }

    @Test
    public void testDoGet_NullContextPath_ThrowsNullPointerException() throws ServletException {
        when(request.getContextPath()).thenReturn(null);
        assertThrows(NullPointerException.class, () -> servlet.doGet(request, response));
    }

    @Test
    public void testDoPost_ForwardToGet() throws ServletException, IOException {
        servlet.doPost(request, response);
        assertEquals("/context-path", response.getWriter().toString());
    }

    @Test
    public void testDoPost_NullRequest_ThrowsNullPointerException() throws ServletException {
        when(request.getContextPath()).thenReturn("/context-path");
        assertThrows(NullPointerException.class, () -> servlet.doPost(null, response));
    }
}