package OOPS;

class Calculator {
    int a, b;

    public Calculator(int x, int y) {
        a = x;
        b = y;
    }

    public int add() {
        return a + b;
    }

    public int subtract() {
        return a - b;
    }
}

class AdvancedCalculator extends Calculator {
    public AdvancedCalculator(int x, int y) {
        super(x, y); // Call the constructor of the parent class
    }

    public int multiply() {
        return a * b;
    }

    public int divide() {
        if (b != 0) {
            return a / b;
        } else {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
    }
}

public class Inheritence {

    public static void main(String[] args) {
        AdvancedCalculator calc = new AdvancedCalculator(10, 5);
        
        System.out.println("Addition: " + calc.add()); // Inherited method
        System.out.println("Subtraction: " + calc.subtract()); // Inherited method
        System.out.println("Multiplication: " + calc.multiply()); // Own method
        System.out.println("Division: " + calc.divide()); // Own method
    }
    
}

