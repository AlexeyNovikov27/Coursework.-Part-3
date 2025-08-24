public class Employee {
    private static int nextId = 1;

    private int id;
    private String fullName;
    private double salary;
    private int department;

    public Employee(String fullName, double salary, int department) {
        this.id = nextId++;
        this.fullName = fullName;
        this.salary = salary;
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getDepartment() {
        return department;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return String.format("ID: %d, ФИО: %s, ЗП: %.2f, Отдел: %d",
                id, fullName, salary, department);
    }
}
