import java.util.List;

public interface EmployeeDataSource {
    List<Employee> loadEmployees(String filePath);
}