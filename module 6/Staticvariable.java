import java.util.Scanner;

class Staticvariable {

    int id;
    String name;
    static String college = "Amity university";

    void getData(int i, String n) {
        id = i;
        name = n;
    }

    void display(){
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("College: " + college);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Staticvariable s1 = new Staticvariable();

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        s1.getData(id, name);
        s1.display();
    }
}