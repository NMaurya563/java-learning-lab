package OOPS;

class Mobile
{
    String brand;
    int price;
    static String name;

    public void show()
    {
        System.out.println(brand + " : " + price + " : " + name);
    }

    public static void show1(Mobile m)
    {
        System.out.println(m.brand + " : " + m.price + " : " + name);
    }

}

public class Static_Keyword {
    public static void main(String[] args) {

        Mobile m1 = new Mobile();
        m1.brand = "Apple";
        m1.price = 100000;
        m1.name = "Smartphone"; // We can also access static variable using class name like Mobile.name = "Smartphone";

        Mobile m2 = new Mobile();
        m2.brand = "Samsung";
        m2.price = 50000;
        m2.name = "Smartphone";

        Mobile m3 = new Mobile();
        m3.brand = "Google";
        m3.price = 70000;
        m3.name = "Smartphone";

        m1.name = "Mobile"; // Changing the static variable name using m1
        // Since name is static, it will change for all instances of Mobile
        //Change in static variable will reflect in all objects of the class


        m1.show();
        m2.show();
        m3.show();
        Mobile.show1(m1);

    }
}
