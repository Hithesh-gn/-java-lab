import java.util.Scanner;

class AccessSpecifierExample {

    private int a;
    int b;
    protected int c;
    public int d;

    public void getValues() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value for private variable a: ");
        a = sc.nextInt();

        System.out.print("Enter value for default variable b: ");
        b = sc.nextInt();

        System.out.print("Enter value for protected variable c: ");
        c = sc.nextInt();

        System.out.print("Enter value for public variable d: ");
        d = sc.nextInt();
    }

    public void display() {
        System.out.println("Private value: " + a);
        System.out.println("Default value: " + b);
        System.out.println("Protected value: " + c);
        System.out.println("Public value: " + d);
    }

    public static void main(String[] args) {
        AccessSpecifierExample obj = new AccessSpecifierExample();
        obj.getValues();
        obj.display();
    }
}