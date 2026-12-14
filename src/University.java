import java.util.ArrayList;
import java.util.List;

public class University {
    private int numberOfEmployees;
    private List<Faculty> faculties = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    public void addFaculty(Faculty faculty) {
        if (!faculties.contains(faculty)) {
            faculties.add(faculty);
        }
    }

    public void addEmployee(Employee employee) {
        for (Employee existing : employees) {
            if (existing.getSocialSecurityNumber().equals(employee.getSocialSecurityNumber())) {
                throw new IllegalArgumentException("Сотрудник с таким социальным кодом уже существует");
            }
        }
        employees.add(employee);
        numberOfEmployees = employees.size();
    }

    public int getNumberOfEmployees() {
        return numberOfEmployees;
    }
}
