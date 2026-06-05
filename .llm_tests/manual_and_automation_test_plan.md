**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Assertions |
| --- | --- | --- |
| `AdminLoginServlet` | Handles admin login | `email` and `password` parameters are not null, `adminObj` is created and stored in session |
| `AdminLogoutServlet` | Handles admin logout | `adminObj` is removed from session, `successMsg` is set and redirect to `admin_login.jsp` |
| `Appointment` | Represents an appointment | `id`, `userId`, `fullName`, `gender`, `age`, `appointmentDate`, `email`, `phone`, `diseases`, `doctorId`, `address`, `status` are not null |

### Automated Test Plan

#### Integration/API Checks

*   Verify `AdminLoginServlet` handles POST requests correctly
*   Verify `AdminLogoutServlet` handles GET requests correctly
*   Verify `Appointment` object is created correctly

#### Regression Suite

*   Test `AdminLoginServlet` with valid and invalid credentials
*   Test `AdminLogoutServlet` with valid and invalid sessions
*   Test `Appointment` object with valid and invalid data

### Manual Test Cases

#### Top User Flows

| Flow | Steps | Expected Results |
| --- | --- | --- |
| Admin Login | 1. Navigate to `admin_login.jsp` 2. Enter valid admin credentials 3. Click login button | Redirect to admin dashboard |
| Admin Logout | 1. Navigate to admin dashboard 2. Click logout button | Redirect to `admin_login.jsp` with success message |
| Appointment Creation | 1. Navigate to appointment creation page 2. Enter valid appointment data 3. Click submit button | Appointment is created and displayed on dashboard |

### Version-Migration Focus

*   Tests likely to break due to dependency/runtime version changes:
    *   `AdminLoginServlet` and `AdminLogoutServlet` may break due to changes in `jakarta.servlet` package
    *   `Appointment` object may break due to changes in `java.io` package
    *   Tests may break due to changes in Java 17 runtime environment