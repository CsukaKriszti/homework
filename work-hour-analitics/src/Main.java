import java.util.List;

public class Main {
    public static void main(String[] args) {
        EmployeeDataSource dataSource = new EmployeeReader();
        WorkHourAnalyzer analyzer = new DefaultWorkHourAnalyzer();

        List<Employee> employees = dataSource.loadEmployees("c:\\docs\\employee_hours.csv");

        System.out.println(employees);
        System.out.println("Total weekly hours: " + analyzer.getWeeklyHours(employees));
        System.out.println("Total average weekly hours: " + analyzer.getAverageHours(employees));
    }
}

