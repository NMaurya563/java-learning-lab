package Basic;
public class Basics1 {
    public static void main(String[] args) {
        System.out.println("Hello world");

        // Type conversion and type casting

        int a = 10;
        byte b = 127;
        // a = b; // Type conversion (widening)
        // b = (byte) a; // Type casting (narrowing)

        float f = 5.5f;
        int c = (int) f; // Type casting (narrowing)
        int d = 258;
        byte e = (byte) d; // Type casting (narrowing) - overflow
        System.out.println(e);  // Output will be 2 due to overflow and wrapping around(258 - 256 = 2)
        // Taking the Modulo of the value which larger than the range of byte (256) to get the actual value stored in byte after overflow

        byte bb = (byte)a; // Type casting (narrowing) - overflow
        System.out.println(bb); 



        int n = (int)f; // Type casting (narrowing)
        System.out.println(n);  // Output will be 5 due to truncation

        // Type promotion in expressions
        byte x = 10;
        byte y = 30;
        int z = x * y; // Type promotion to int
        System.out.println(z);
    }
}
