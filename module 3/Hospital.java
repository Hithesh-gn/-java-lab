class Hospital {

    // Static Nested Class
    static class Doctor {
        int doctorId;
        String doctorName;
        String specialization;

        // Constructor
        Doctor(int doctorId, String doctorName, String specialization) {
            this.doctorId = doctorId;
            this.doctorName = doctorName;
            this.specialization = specialization;
        }

        // Method to display doctor details
        void displayDoctor() {
            System.out.println("Doctor ID      : " + doctorId);
            System.out.println("Doctor Name    : " + doctorName);
            System.out.println("Specialization : " + specialization);
        }
    }

    public static void main(String[] args) {

        // Creating object of static nested class
        Doctor d1 = new Doctor(101, "Dr. Rajesh", "Cardiologist");

        System.out.println("Doctor Details");
        System.out.println("--------------");
        d1.displayDoctor();
    }
}