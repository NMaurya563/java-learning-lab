package OOPS;

class Human {
    private int age = 17;
    private String name = "Nitish";

    // Getter methods to access private variables
    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    // Setter methods to modify private variables (if needed)
    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }
}

public class Encapsulation1 {
    
    public static void main(String[] args) {
        Human h1 = new Human();
        h1.setAge(25);
        h1.setName("Nitish");
        System.out.println("Name: " + h1.getName() + ", Age: " + h1.getAge());
    }
}
