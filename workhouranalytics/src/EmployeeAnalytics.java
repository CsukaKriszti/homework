import java.util.ArrayList;
import java.util.List;

public class EmployeeAnalytics {


    public static List<Integer> getWeeklyHours(List<Employee> employees) {
        List<Integer> weeklyTotals = new ArrayList<>();
        for (Employee employee : employees) {
            int totalHours = 0;
            for (int hour : employee.getWorkHours()) {
                totalHours += hour;
            }
            weeklyTotals.add(totalHours);
        }
        return weeklyTotals;
    }

    public static List<Double> getAverageHours(List<Employee> employees) {
        List<Double> totalAverages = new ArrayList<>();
        List<Integer> weeklyTotals = getWeeklyHours(employees);

        for (int i = 0; i < employees.size(); i++) {
            int totalHours = weeklyTotals.get(i);
            int daysWorked = employees.get(i).getWorkHours().size();
            double avgHours = (double) totalHours / daysWorked;
            totalAverages.add(avgHours);
        }

        return totalAverages;
    }
}