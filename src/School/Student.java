package School;

public class Student {
    private String name;
    private int idNumber;

    // Static variable for auto-assigning IDs
    private static int nextID = 1;

    // Original constructor
    public Student(String name, int idNumber) {
        this.name = name;
        this.idNumber = idNumber;
    }

    // NEW constructor for Problem 9
    public Student(String name) {
        this.name = name;
        this.idNumber = nextID;
        nextID++;
    }

    public void changeName(String newName) {
        this.name = newName;
    }

    public boolean precedesById(Student other) {
        return this.idNumber < other.idNumber;
    }

    @Override
    public String toString() {
        return "Student Name: " + name + ", ID: " + idNumber;
    }
}
