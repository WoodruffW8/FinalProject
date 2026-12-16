package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import util.Util;

@Getter
@ToString
@EqualsAndHashCode
public class Department {

    private final String departmentId;

    @Setter(lombok.AccessLevel.NONE)
    private String departmentName;

    private static int nextId = 1;

    /**
     * Checks if a department name contains only letters and spaces
     * @param departmentName the department name to check
     * @return true if the department name is valid, otherwise false
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.isEmpty()) {
            return false;
        }

        for (int i = 0; i < departmentName.length(); i++) {
            char c = departmentName.charAt(i);

            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }

        return true;
    }

    /**
     * Creates a department with an automatically generated ID
     * Sets the fields to null if the department name is invalid
     * @param departmentName the name of the department
     */
    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId);
            nextId++;
            this.departmentName = Util.toTitleCase(departmentName);
        } else {
            this.departmentId = null;
            this.departmentName = null;
        }
    }

    /**
     * Updates the department name if the new name is valid
     * @param departmentName the new department name
     */
    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }
}