import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DefaultWorkHourAnalyzer implements WorkHourAnalyzer {

    @Override
    public List<Integer> getWeeklyHours(List<Employee> employees) {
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

    @Override
    public List<Double> getAverageHours(List<Employee> employees) {
        List<Double> totalAverages = new ArrayList<>();
        List<Integer> weeklyTotals = getWeeklyHours(employees);

        for (int i = 0; i < employees.size(); ++i) {
            int totalHours = weeklyTotals.get(i);
            int daysWorked = employees.get(i).getWorkHours().size();
            double avgHours = (double) totalHours / (double) daysWorked;
            totalAverages.add(avgHours);
        }
        return totalAverages;
    }

    @Override
    public Map<String, Double> getDepartmentWeeklyAverages(List<Employee> employees) {
        Map<String, Double> departmentAverages = new HashMap<>();
        for (Employee employee : employees) {
            int count = 0;
            for (int hour : employee.getWorkHours())
            count += hour;
            String department = employee.getDepartment();
            if ()
        }


        return departmentAverages;
    }


}