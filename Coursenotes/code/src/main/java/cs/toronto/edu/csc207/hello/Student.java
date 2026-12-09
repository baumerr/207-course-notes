package cs.toronto.edu.csc207.hello;

public class Student extends Person{

    private String studentNumber;

    public String getStudentNumber() {
        return studentNumber;
    }

    public Student(String name) {
        super(name);
    }
}
