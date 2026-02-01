import java.util.ArrayList;
import java.util.List;

public class Employee {
    private String name;
    private String department;
    private List<Integer> workHours;

    public Employee(String name, String department, List<Integer> workHours) {
        this.name = name;
        this.department = department;
        this.workHours = new ArrayList<>(workHours);
    }

    public Employee(String name, String department) {
        this.name = name;
        this.department = department;
        this.workHours = new ArrayList<>();
    }

    public String getDepartment() {
        return this.department;
    }

    public String getName() {
        return this.name;
    }

    public List<Integer> getWorkHours() {
        return this.workHours;
    }

    public String toString() {
        return "Employee{department=" + this.department + "', name='" + this.name + "', workHours=" + String.valueOf(this.workHours) + "}";
    }

    public void addDailyHour(int hour) {
        this.workHours.add(hour);
    }
}