package OOPS.Calculator;

public class Test {
    public static void main(String[] args) {
        VeryAdvCalc calc = new VeryAdvCalc(10, 5);
        
        System.out.println("Addition: " + calc.add()); // Inherited method
        System.out.println("Subtraction: " + calc.subtract()); // Inherited method
        System.out.println("Multiplication: " + calc.multiply()); // Own method
        System.out.println("Division: " + calc.divide()); // Own method
        System.out.println("Power: " + calc.power()); // Own method
    }
}
