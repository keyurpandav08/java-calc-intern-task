public final class Calculator {

    public static double add(double a, double b){
        return a + b;
    }
    public static double subtract(double a, double b)
    {
        return a - b;
    }
    public static double multiply(double a, double b){
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("⚠️  Divide by zero detected!");
            return (a > 0) ? Double.POSITIVE_INFINITY
                    : Double.NEGATIVE_INFINITY;
        }
        return a / b;
    }
}