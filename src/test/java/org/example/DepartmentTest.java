package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DepartmentTest {

    @Test
    public void testValidDepartmentName() {
        assertTrue(Department.isDepartmentNameValid("Computer Science"));
    }

    @Test
    public void testInvalidDepartmentNameWithNumber() {
        assertFalse(Department.isDepartmentNameValid("Computer Science 2"));
    }

    @Test
    public void testInvalidDepartmentNameWithSymbol() {
        assertFalse(Department.isDepartmentNameValid("Computer-Science"));
    }

    @Test
    public void testInvalidEmptyDepartmentName() {
        assertFalse(Department.isDepartmentNameValid(""));
    }

    @Test
    public void testConstructorValidDepartment() {
        Department department = new Department("Computer Science");

        assertNotNull(department.getDepartmentId());
        assertEquals("Computer Science", department.getDepartmentName());
    }

    @Test
    public void testConstructorInvalidDepartment() {
        Department department = new Department("Computer Science 2");

        assertNull(department.getDepartmentId());
        assertNull(department.getDepartmentName());
    }

    @Test
    public void testSetDepartmentNameValid() {
        Department department = new Department("Computer Science");

        department.setDepartmentName("Software Engineering");

        assertEquals("Software Engineering", department.getDepartmentName());
    }

    @Test
    public void testSetDepartmentNameInvalid() {
        Department department = new Department("Computer Science");

        department.setDepartmentName("Software Engineering 2");

        assertEquals("Computer Science", department.getDepartmentName());
    }
}