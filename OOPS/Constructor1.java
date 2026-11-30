package OOPS;


class Human {
    private int age;
    private String name;

    // Constructor to initialize the variables]

    public Human()   // Default constructor
    {
        age = 17;
        name = "Nitish";
    }
    public Human(int age, String name)   // Parameterized constructor
    {
        this.age = age;
        this.name = name;
    }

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


public class Constructor1 {
    
}
