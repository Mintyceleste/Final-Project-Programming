package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.example.util.Util;

@ToString
@EqualsAndHashCode
@Getter
public class Department {
  private String departmentId;
  private String departmentName;

  private static int nextId = 1;

    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId++);
            this.departmentName = Util.toTitleCase(departmentName);
        } else {
            this.departmentId = null;
            this.departmentName = null;
        }
    }

    /**
     * checks if the department name is valid if its empty or null its false
     * @param departmentName the department name
     * @return if its a valid department name or not
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.isEmpty()) {
            return false;
        }

        for (int i = 0; i < departmentName.length(); i++) {
            if (!Character.isLetter(departmentName.charAt(i)) && departmentName.charAt(i) != ' ') {
                return false;
            }
        }
        return true;
    }

    /**
     *updates the department name in titlecase form if its valid
     * @param departmentName the name of the department
     */
    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }
}
