public class ss9_3 {
    public static class Employee {
        String name;
        double salary;

        public Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }
        public String toString() {
            return "Employee (name='" + name + "', salary=" + salary + ")";
        }
    }
    public static class Manager extends Employee {
        String department;
        public Manager(String name, double salary, String department) {
            super(name, salary);
            this.department = department;
        }
        public String toString() {
            return "Manager (name='" + name + "', salary=" + salary + ", department='" + department + "')";
        }
    }
    public static void main(String[] args) {
        Employee employee = new Employee("Le Thi C", 5000.0);
        Manager manager = new Manager("Tran Van D", 8000.0, "Sales");

        System.out.println(employee);
        System.out.println(manager);
    }
}
