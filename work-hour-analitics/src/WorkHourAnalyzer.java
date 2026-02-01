import java.util.List;
import java.util.Map;

public interface WorkHourAnalyzer {
    List<Integer> getWeeklyHours(List<Employee> employees);
    List<Double> getAverageHours(List<Employee> employees);
    Map<String, Double> getDepartmentWeeklyAverages(List<Employee> employees);
}
