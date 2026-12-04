import java.util.ArrayList;
import java.util.List;

public class Faculty {
    public String name;
    public Employee dean;
    public List<Institute> institutes = new ArrayList<>();

    public Faculty(String name) {
        this.name = name;
    }

    public void appointDean(Employee employee) {
        dean = employee;
    }

    public void addInstitute(Institute institute) {
        if (!institutes.contains(institute)) institutes.add(institute);
    }
}
