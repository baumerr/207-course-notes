package cs.toronto.edu.csc207.hello;

public class Person {

    private String name;

    public Person(String name) {
        this.name = name; // Python's self is like Java's this
    }

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        name = newName;
    }
}
