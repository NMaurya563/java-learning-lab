package Basic;
public class Operator {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        // Arithmetic Operators
        System.out.println("a + b = " + (a + b)); // Addition
        System.out.println("a - b = " + (a - b)); // Subtraction
        System.out.println("a * b = " + (a * b)); // Multiplication
        System.out.println("b / a = " + (b / a)); // Division
        System.out.println("b % a = " + (b % a)); // Modulo

        // Relational Operators
        System.out.println("a == b: " + (a == b)); // Equal to
        System.out.println("a != b: " + (a != b)); // Not equal to
        System.out.println("a > b: " + (a > b));   // Greater than
        System.out.println("a < b: " + (a < b));   // Less than
        System.out.println("a >= b: " + (a >= b)); // Greater than or equal to
        System.out.println("a <= b: " + (a <= b)); // Less than or equal to

        // Logical Operators
        boolean x = true;
        boolean y = false;
        System.out.println("x && y: " + (x && y)); // Logical AND
        System.out.println("x || y: " + (x || y)); // Logical OR
        System.out.println("!x: " + (!x));         // Logical NOT

        // Assignment Operators
        int c = 5;
        c += 10; // Equivalent to c = c + 10;
        System.out.println("c after += 10: " + c);

        // Increment and Decrement Operators
        int d = 5;

        // Post-increment
        System.out.println("d (post-increment): " + d++); // Prints 5, then d becomes 6
        System.out.println("d after post-increment: " + d); // Prints 6
        // Pre-increment
        d = 5; // Reset d to 5
        System.out.println("d (pre-increment): " + ++d); // d becomes 6, then prints 6
        
        // Post-decrement
        d = 5; // Reset d to 5
        System.out.println("d (post-decrement): " + d--); // Prints 5, then d becomes 4
        System.out.println("d after post-decrement: " + d); // Prints 4
        // Pre-decrement
        d = 5; // Reset d to 5
        System.out.println("d (pre-decrement): " + --d); // d becomes 4, then prints 4
        
        
    }
}
