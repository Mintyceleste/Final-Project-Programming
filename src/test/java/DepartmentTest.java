import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DepartmentTest {

    @Test
    void testIsDepartmentNameValid_valid() {
        String departmentName = "Computer Science and math";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(departmentName);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_invalid() {
        String departmentName = "Calculus1 and 2";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(departmentName);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_empty() {
        String departmentName = "";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(departmentName);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetDepartmentName_valid() {
        Department department = new Department("Computer Science");
        department.setDepartmentName("physics");
        String expected = "Physics";
        String result = department.getDepartmentName();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetDepartmentName_invalid() {
        Department department = new Department("Mathematics");
        department.setDepartmentName("Programming23");
        String expected = "Mathematics";
        String result = department.getDepartmentName();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetDepartmentName_invalid_specialChar() {
        Department department = new Department("Mathematics");
        department.setDepartmentName("MATH!!!!");
        String expected = "Mathematics";
        String result = department.getDepartmentName();
        Assertions.assertEquals(expected, result);
    }
}
