import java.util.List;


public class Main {
    public static void main(String[] args) {
        EmployeeReader employeeReader = new EmployeeReader();
        List<Employee> employees = employeeReader.parseCsv("d:\\A&K suli dokumentumok\\employee_hours.csv");
        System.out.println(employees);
        EmployeeAnalytics employeeAnalytics = new EmployeeAnalytics();
        System.out.println("Total weekly hours: " + employeeAnalytics.getWeeklyHours(employees));
        System.out.println("Total average weekly hours " + employeeAnalytics.getAverageHours(employees));
    }
}