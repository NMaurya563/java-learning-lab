package OOPS.Access_Modifier;

import OOPS.Access_Modifier.AM_Classes.*;

class C extends A
{
      public void display() {
        
        System.out.println("Marks1: " + marks1); // Accessible because C is a subclass of A and marks1 is protected
}
}

public class Demo {
    public static void main(String[] args) {
        A obj = new A();
        System.out.println("Marks: " + obj.marks); 
        B bObj = new B();
        // System.out.println("Value from B: " + bObj.Value());  // Accessing private variable through public method
        // This can gave an error if we try to access value directly like bObj.value because it's private and not accessible outside class B

       // System.out.println("Marks1: " + obj.marks1); // Accessible because C is a subclass of A and marks1 is protected
        // System.out.println("Marks1: " + obj.marks1); // This will give an error because marks1 is protected and not accessible through an instance of A
        // We can not use protected outside the package or through an instance of the class, but we can access it through inheritance (like in class C which extends A)

        C Obj2 = new C();
        Obj2.display(); // This will work because C is a subclass of A and can access protected members of A



    }
}
