// MODEL CLASS — represents one student record
// Demonstrates ENCAPSULATION: private fields + public getters/setters

public class Student {

    private int id;
    private String name;
    private String rollNumber;
    private String branch;
    private double marks;

    // Constructor used when adding a new student (no id yet — MySQL auto-generates it)
    public Student(String name, String rollNumber, String branch, double marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.branch = branch;
        this.marks = marks;
    }

    // Constructor used when reading from database (id already exists)
    public Student(int id, String name, String rollNumber, String branch, double marks) {
        this.id = id;
        this.name = name;
        this.rollNumber = rollNumber;
        this.branch = branch;
        this.marks = marks;
    }

    // Getters
    public int getId()           { return id; }
    public String getName()      { return name; }
    public String getRollNumber(){ return rollNumber; }
    public String getBranch()    { return branch; }
    public double getMarks()     { return marks; }

    // Setters
    public void setName(String name)         { this.name = name; }
    public void setRollNumber(String roll)   { this.rollNumber = roll; }
    public void setBranch(String branch)     { this.branch = branch; }
    public void setMarks(double marks)       { this.marks = marks; }

    // Nicely print a student record
    @Override
    public String toString() {
        return String.format("| %-4d | %-20s | %-10s | %-10s | %-6.2f |",
                id, name, rollNumber, branch, marks);
    }
}
