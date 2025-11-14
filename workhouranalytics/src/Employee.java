
import java.util.List;

public class Employee {

    private String name;
    private String department;
    private List<Integer> workHours;


    public Employee(String name, String department, List<Integer> workHours) {
        this.name = name;
        this.department = department;
        this.workHours = workHours;
    }

    public Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public String getName() {
        return name;
    }

    public List<Integer> getWorkHours() {
        return workHours;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "department='" + department + '\'' +
                ", name='" + name + '\'' +
                ", workHours=" + workHours +
                '}';
    }

    public void addDailyHour(int hour) {
        this.workHours.add(hour);
    }
}