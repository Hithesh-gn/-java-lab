class University {

    // Static Nested Class
    static class Department {
        int deptId;
        String deptName;
        String hod;

        // Constructor
        Department(int deptId, String deptName, String hod) {
            this.deptId = deptId;
            this.deptName = deptName;
            this.hod = hod;
        }

        // Method to display department details
        void displayDepartment() {
            System.out.println("Department ID   : " + deptId);
            System.out.println("Department Name : " + deptName);
            System.out.println("HOD             : " + hod);
        }
    }

    public static void main(String[] args) {

        // Creating object of static nested class
        Department d1 = new Department(101, "Computer Science", "Dr. Kumar");

        System.out.println("Department Details");
        System.out.println("------------------");
        d1.displayDepartment();
    }
}