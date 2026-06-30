public class Employee1 {
    int empId;
    String name;
    double salary;

    Employee1() {
        this(101);
    }

    Employee1(int empId) {
        this(empId, "Hithesh");
    }

    Employee1(int empId, String name) {
        this(empId, name, 50000);
    }

    Employee1(int empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        Employee1 e = new Employee1();
        e.display();
    }
}