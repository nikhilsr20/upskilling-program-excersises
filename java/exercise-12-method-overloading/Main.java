public class Main {
    static int add(int a, int b) {
        return a + b;
    }

    static double add(double a, double b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        System.out.println("Two integers: " + add(4, 6));
        System.out.println("Two doubles: " + add(4.5, 6.7));
        System.out.println("Three integers: " + add(1, 2, 3));
    }
}
