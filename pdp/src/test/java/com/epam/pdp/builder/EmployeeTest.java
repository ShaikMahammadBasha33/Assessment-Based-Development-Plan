package com.epam.pdp.builder;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EmployeeTest {

    @Test
    void shouldBuildEmployeeWithRequiredFields() {
        Employee employee = Employee.builder(101, "Mahammad").build();

        assertEquals(101, employee.getId());
        assertEquals("Mahammad", employee.getName());
        assertNull(employee.getDepartment());
        assertNull(employee.getEmail());
        assertEquals(0.0, employee.getSalary());
    }

    @Test
    void shouldBuildEmployeeWithOptionalFields() {
        Employee employee = Employee.builder(101, "Mahammad")
                .department("Engineering")
                .email("mahammad@example.com")
                .salary(25000)
                .build();

        assertEquals("Engineering", employee.getDepartment());
        assertEquals("mahammad@example.com", employee.getEmail());
        assertEquals(25000.0, employee.getSalary());
    }

    @Test
    void shouldRejectNonPositiveId() {
        assertThrows(IllegalArgumentException.class, () -> Employee.builder(0, "Mahammad"));
    }

    @Test
    void shouldRejectNullOrBlankName() {
        assertThrows(IllegalArgumentException.class, () -> Employee.builder(101, null));
        assertThrows(IllegalArgumentException.class, () -> Employee.builder(101, ""));
        assertThrows(IllegalArgumentException.class, () -> Employee.builder(101, "   "));
    }

    @Test
    void shouldRejectNegativeSalary() {
        assertThrows(IllegalArgumentException.class,
                () -> Employee.builder(101, "Mahammad").salary(-1));
    }
}
