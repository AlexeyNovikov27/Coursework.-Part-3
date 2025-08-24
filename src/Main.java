public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook(10);

        System.out.println("Добавление сотрудников:");
        System.out.println("Добавлен: " + book.addEmployee(new Employee("Иванов Иван Иванович", 50000, 1)));
        System.out.println("Добавлен: " + book.addEmployee(new Employee("Петров Петр Петрович", 60000, 1)));
        System.out.println("Добавлен: " + book.addEmployee(new Employee("Александрова Александра Александровна", 40000, 2)));
        System.out.println("Добавлен: " + book.addEmployee(new Employee("Алексеев Алексей Алексеевич", 70000, 2)));
        System.out.println("Добавлен: " + book.addEmployee(new Employee("Сергеев Сергей Сергеич", 55000, 3)));
        System.out.println("\nВсе сотрудники:");
        for (Employee emp : book.getAllEmployees()) {
            System.out.println(emp);
        }

        System.out.println("\nПоиск сотрудника по ID 3:");
        Employee found = book.getEmployeeById(3);
        System.out.println(found != null ? found : "Сотрудник не найден");
        System.out.println("\nУдаление сотрудника с ID 2:");
        System.out.println("Удален: " + book.removeEmployee(2));

        System.out.println("\nСотрудники после удаления:");
        for (Employee emp : book.getAllEmployees()) {
            System.out.println(emp);
        }

        System.out.println("\nОбщая сумма ЗП: " + book.calculateTotalSalary());
        System.out.println("Средняя ЗП: " + book.calculateAverageSalary());

        Employee min = book.findEmployeeWithMinSalary();
        System.out.println("Сотрудник с минимальной ЗП: " + (min != null ? min.getFullName() : "нет данных"));

        Employee max = book.findEmployeeWithMaxSalary();
        System.out.println("Сотрудник с максимальной ЗП: " + (max != null ? max.getFullName() : "нет данных"));

        System.out.println("\n--- Фильтрация по ЗП ---");
        book.printEmployeesWithSalaryLessThan(55000);
        book.printEmployeesWithSalaryGreaterOrEqual(55000);
        System.out.println("\n--- Индексация ЗП на 10% ---");
        book.indexSalaries(10);
        System.out.println("ЗП после индексации:");
        for (Employee emp : book.getAllEmployees()) {
            System.out.printf("%s: %.2f%n", emp.getFullName(), emp.getSalary());
        }
    }
}
