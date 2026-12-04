public abstract class Employee {
    public int id;
    public String name;
    public String email;
    public static int counter;

    protected Employee(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        counter++;
    }

    public void updateEmail(String email) {
        this.email = email;
    }

    public static int countEmployees() {
        return counter;
    }
}
