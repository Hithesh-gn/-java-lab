class AccessExample {

    private int a = 10;      // private variable
    int b = 20;              // default variable
    protected int c = 30;    // protected variable
    public int d = 40;       // public variable

    private void showA() {
        System.out.println("Private value: " + a);
    }

    void showB() {
        System.out.println("Default value: " + b);
    }

    protected void showC() {
        System.out.println("Protected value: " + c);
    }

    public void showD() {
        System.out.println("Public value: " + d);
    }

    public static void main(String[] args) {

        AccessExample obj = new AccessExample();

        obj.showA();
        obj.showB();
        obj.showC();
        obj.showD();
    }
}