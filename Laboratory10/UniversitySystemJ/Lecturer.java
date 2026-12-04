import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchAssociate {
    public List<Course> teaches = new ArrayList<>();

    public Lecturer(int id, String name, String email, String fieldOfStudy) {
        super(id, name, email, fieldOfStudy);
    }

    public String assignCourse(Course course) {
        if (course == null) return "Курс не выбран";
        if (teaches.contains(course)) return "Курс уже назначен";
        teaches.add(course);
        return "Назначен курс: " + course.getDetails();
    }

    public boolean removeCourse(Course course) {
        return teaches.remove(course);
    }

    public String listCourses() {
        String result = "";
        for (Course course : teaches) result += course.getDetails() + "\n";
        return result;
    }
}
