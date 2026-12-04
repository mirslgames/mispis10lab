public class Course {
    public int id;
    public String name;
    public int hours;

    public Course(int id, String name, int hours) {
        this.id = id;
        this.name = name;
        this.hours = hours;
    }

    public String getDetails() {
        return name + " (" + hours + " ч/нед.)";
    }
}
