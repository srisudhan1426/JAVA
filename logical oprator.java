
class LogicalOperators {
    public static void main(String[] args) {

        int a = 10;
        int b = 5;

        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // Logical AND
        System.out.println("AND (&&): " + (a > b && b > 0));

        // Logical OR
        System.out.println("OR (||): " + (a > b || b < 0));

        // Logical NOT
        System.out.println("NOT (!): " + !(a > b));
    }
}
