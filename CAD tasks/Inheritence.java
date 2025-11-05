class BasicCalculator {
    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Cannot divide by zero");
            return 0;
        }
        return a / b;
    }
}

class ScientificCalculator extends BasicCalculator {
    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    public double squareRoot(double num) {
        return Math.sqrt(num);
    }

    public double sin(double angle) {
        return Math.sin(Math.toRadians(angle));
    }

    public double cos(double angle) {
        return Math.cos(Math.toRadians(angle));
    }

    public double tan(double angle) {
        return Math.tan(Math.toRadians(angle));
    }

    public double log(double num) {
        return Math.log10(num);
    }

    public double ln(double num) {
        return Math.log(num);
    }
}

class AdvancedCalculator extends ScientificCalculator {
    public long factorial(int n) {
        if (n < 0) return -1;
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public double percentage(double total, double percent) {
        return (total * percent) / 100;
    }

    public double modulus(double a, double b) {
        return a % b;
    }
}

public class Inheritence {
    public static void main(String[] args) {
        AdvancedCalculator calc = new AdvancedCalculator();

        System.out.println("Addition: " + calc.add(5, 3));
        System.out.println("Subtraction: " + calc.subtract(10, 4));
        System.out.println("Multiplication: " + calc.multiply(2, 6));
        System.out.println("Division: " + calc.divide(12, 3));
        System.out.println("Power: " + calc.power(2, 3));
        System.out.println("Square Root: " + calc.squareRoot(49));
        System.out.println("Sin(30): " + calc.sin(30));
        System.out.println("Cos(60): " + calc.cos(60));
        System.out.println("Tan(45): " + calc.tan(45));
        System.out.println("Log(100): " + calc.log(100));
        System.out.println("Ln(2.718): " + calc.ln(2.718));
        System.out.println("Factorial(5): " + calc.factorial(5));
        System.out.println("Percentage(200,15): " + calc.percentage(200, 15));
        System.out.println("Modulus(10,3): " + calc.modulus(10, 3));
    }
}
