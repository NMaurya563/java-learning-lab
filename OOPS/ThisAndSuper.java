package OOPS;

class A{
    public A(){
        super(); // Call the constructor of the Object class (parent class of all classes)
        System.out.println("In A");
    }
    public A(int x){
        super(); // Call the default constructor of class A
        System.out.println("In A with parameter: " + x);
    }

}

class B extends A{
    public B(){
        super(); // Call the constructor of class A
        System.out.println("In B");
    }
    public B(int x){
       // super(x); // Call the parameterized constructor of class A
       this(); // Call the default constructor of class B
        System.out.println("In B with parameter: " + x);
    }

}

class C{

}


public class ThisAndSuper {
    public static void main(String[] args) {
        B b = new B(5);
        
    }
    
}
