package nci.advanced_programming.inpersonproject.models;

public class Student {
    private int studentID;
    private String name;

    public Student(int studentID, String name){
        this.studentID = studentID;
        this.name = name;
    }
    

    public void setstudentID(int studentID){
        this.studentID = studentID;
    }

    public void setName(String name){
        this.name = name;
    }

    public int getStudentID(){
        return studentID;
    }
    public String getName(){
        return name;
    }
}   
