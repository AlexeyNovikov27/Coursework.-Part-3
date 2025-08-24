public class EmployeeBook {
    private Employee[] employees;
    private int size;

    public EmployeeBook(int capacity) {
        this.employees = new Employee[capacity];
        this.size = 0;
    }

    public boolean addEmployee(Employee employee) {
        if (size >= employees.length) {
            return false;
        }

        employees[size] = employee;
        size++;
        return true;
    }

    public boolean removeEmployee(int id) {
        for (int i = 0; i < size; i++) {
            if (employees[i] != null && employees[i].getId() == id) {
                employees[i] = null;
                for (int j = i; j < size - 1; j++) {
                    employees[j] = employees[j + 1];
                }
                employees[size - 1] = null;
                size--;
                return true;
            }
        }
        return false;
    }

    public Employee getEmployeeById(int id) {
        for (int i = 0; i < size; i++) {
            if (employees[i] != null && employees[i].getId() == id) {
                return employees[i];
            }
        }
        return null;
    }

    public Employee[] getAllEmployees() {
        Employee[] result = new Employee[size];
        System.arraycopy(employees, 0, result, 0, size);
        return result;
    }

    public double calculateTotalSalary() {
        double total = 0;
        for (int i = 0; i < size; i++) {
            if (employees[i] != null) {
                total += employees[i].getSalary();
            }
        }
        return total;
    }

    public Employee findEmployeeWithMinSalary() {
        if (size == 0) return null;

        Employee minEmployee = null;
        for (int i = 0; i < size; i++) {
            if (employees[i] != null) {
                if (minEmployee == null || employees[i].getSalary() < minEmployee.getSalary()) {
                    minEmployee = employees[i];
                }
            }
        }
        return minEmployee;
    }

    public Employee findEmployeeWithMaxSalary() {
        if (size == 0) return null;

        Employee maxEmployee = null;
        for (int i = 0; i < size; i++) {
            if (employees[i] != null) {
                if (maxEmployee == null || employees[i].getSalary() > maxEmployee.getSalary()) {
                    maxEmployee = employees[i];
                }
            }
        }
        return maxEmployee;
    }

    public double calculateAverageSalary() {
        if (size == 0) return 0;
        return calculateTotalSalary() / size;
    }

    public void indexSalaries(double percentage) {
        for (int i = 0; i < size; i++) {
            if (employees[i] != null) {
                double newSalary = employees[i].getSalary() * (1 + percentage / 100);
                employees[i].setSalary(newSalary);
            }
        }
    }

    public void printEmployeesWithSalaryLessThan(double threshold) {
        System.out.println("Сотрудники с ЗП меньше " + threshold + ":");
        for (int i = 0; i < size; i++) {
            if (employees[i] != null && employees[i].getSalary() < threshold) {
                System.out.printf("ID: %d, ФИО: %s, ЗП: %.2f%n",
                        employees[i].getId(), employees[i].getFullName(), employees[i].getSalary());
            }
        }
    }

    public void printEmployeesWithSalaryGreaterOrEqual(double threshold) {
        System.out.println("Сотрудники с ЗП больше или равно " + threshold + ":");
        for (int i = 0; i < size; i++) {
            if (employees[i] != null && employees[i].getSalary() >= threshold) {
                System.out.printf("ID: %d, ФИО: %s, ЗП: %.2f%n",
                        employees[i].getId(), employees[i].getFullName(), employees[i].getSalary());
            }
        }
    }
}
