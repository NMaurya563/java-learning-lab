package Basic;
public class MyString {
    public static void main(String[] args) {

        // String is a class in Java, and we can create string objects using the new keyword or by directly assigning string literals.
        // String is immutable, which means once a string object is created, it cannot be changed. 
        // When we modify a string, a new string object is created in memory.
        
        
        String name = new String();
        name = "nitish";
        name = "nitsh" + " maurya";
        System.out.println(name);
        System.out.println("Hello "+ name);

        String name1 = "rahul"; // This can be directly assigned without using the new keyword
        System.out.println(name1);


    }
}
