class Employee2 {
    String name;

    Employee2(String name) {
        this.name = name;
    }

    void calculateSalary() {
        System.out.println("Calculating salary for Employee");
    }
}

class Manager2 extends Employee2 {
    Manager2(String name) {
        super(name);
    }

    @Override
    void calculateSalary() {
        System.out.println("Manager " + name + " Salary: Rs. 80000");
    }
}

class Developer extends Employee2 {
    Developer(String name) {
        super(name);
    }

    @Override
    void calculateSalary() {
        System.out.println("Developer " + name + " Salary: Rs. 60000");
    }
}

class Tester extends Employee2 {
    Tester(String name) {
        super(name);
    }

    @Override
    void calculateSalary() {
        System.out.println("Tester " + name + " Salary: Rs. 50000");
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {

        // Array of superclass references
        Employee2[] employees = {
                new Manager2("Rahul"),
                new Developer("Priya"),
                new Tester("Arun")
        };

        // Runtime polymorphism
        for (Employee2 emp : employees) {
            emp.calculateSalary();
        }
    }
}