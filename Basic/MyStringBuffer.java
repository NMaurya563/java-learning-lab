package Basic;
public class MyStringBuffer {
    public static void main(String[] args) {
        // StringBuffer is a mutable sequence of characters. It is used when we need to modify the string frequently.
        // StringBuffer is synchronized, which means it is thread-safe. However, it may have performance overhead due to synchronization.
        // StringBuilder is similar to StringBuffer but is not synchronized, making it faster for single-threaded applications.

        StringBuffer sb = new StringBuffer("Hello");
        sb.append(" World");
        System.out.println(sb); // Output: Hello World

        sb.insert(5, ",");
        System.out.println(sb); // Output: Hello, World

        sb.replace(6, 11, "Java");
        System.out.println(sb); // Output: Hello, Java

        sb.delete(5, 6);
        System.out.println(sb); // Output: Hello Java

        sb.reverse();
        System.out.println(sb); // Output: avaJ olleH
    }
}
