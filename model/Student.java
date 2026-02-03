package model;

public class Student {

    private int id;
    private String name;
    private String rollNo;
    private int marks;

    public Student(int id, String name, String rollNo, int marks) {
        this.id = id;
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getRollNo() { return rollNo; }
    public int getMarks() { return marks; }
}
