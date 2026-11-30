package OOPS.Calculator;

public class AdvCalc extends Calc {
    public AdvCalc(int x, int y) {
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
