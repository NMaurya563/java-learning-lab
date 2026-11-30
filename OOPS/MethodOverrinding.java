package OOPS;

class A
{
    public void show()
    {
        System.out.println("In Show of A");
    }
    public void config()
    {
        System.out.println("In Config of A");
    }
}

class B extends A
{
    public void show(){
        System.out.println("In Show of B"); 
    }

}


public class MethodOverrinding {
    public static void main(String[] args) {
        B obj = new B();
        obj.show();
        obj.config();

    }
    
}
