package OOPS.Polymorphism;

class A
{
    public void show()
    {
        System.out.println("In Show of A");
    }
}
class B extends A
{
 public void show()
    {
        System.out.println("In Show of B");
    }
}
class C extends A
{
    public void show()
    {
        System.out.println("In Show of C");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
    
    B obj1 = new B();
    obj1.show(); // This will call the show method of class A because B inherits from A and does not override the show method
    
    A obj2 = new B(); // This is an example of polymorphism where a reference of type A is pointing to an object of type B
    obj2.show(); // This will call the show method of class B because obj2 is an object of type B

}
    
}
