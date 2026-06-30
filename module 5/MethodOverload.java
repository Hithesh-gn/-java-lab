class MethodOverload {

    void display(String msg) {
        System.out.println("String value: " + msg);
    }

    void display(int num) {
        System.out.println("Integer value: " + num);
    }

    public static void main(String[] args) {

        MethodOverload obj = new MethodOverload();

        obj.display("Hiiii..!!");
        obj.display(328);
    }
}