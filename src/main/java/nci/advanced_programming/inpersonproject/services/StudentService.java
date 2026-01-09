package nci.advanced_programming.inpersonproject.services;

import java.util.ArrayList;
import java.util.HashMap;

import nci.advanced_programming.inpersonproject.models.Student;

public class StudentService {
    //Where do I put the static??
    private static HashMap<Integer, Student> students = new HashMap<>();;

    public StudentService() {
        // add example students
    }
    
    //create a student
    public Student createStudent(Student student){
        if (students.containsKey(student.getStudentID())){
            return null;
        }
        students.put(student.getStudentID(), student);
        return student;
    }

    public Student createStudent(int id, String name){
        Student newStudent = new Student(id, name);
        students.put(id, newStudent);
        return newStudent;
    }

    //get a specific student
    public Student getStudentByID(int id){
        if (!students.containsKey(id)){
            return null;
        }
        return students.get(id);
    }

    //get all students
    public ArrayList<Student> getStudentArray(){
        ArrayList<Student> allStudents = new ArrayList<>();
        students.values().forEach(student -> allStudents.add(student));
        return allStudents;
    }

    //edit a student
    public Student editStudent(int id, Student stud){
        if (students.containsKey(id)){
            Student editedStudent = stud;
            editedStudent.setstudentID(id);
            students.put(id, editedStudent);
            return editedStudent;
        }
        return null;           
    }

    //delete a student
    public Student deleteStudent(int id){
        if (!students.containsKey(id)){
            return null;
        }
        if(students.isEmpty()){
            return new Student(-13, "e");
        }

        Student delStudent = students.get(id);
        students.remove(id);
        return delStudent;
    }

    //utility
    public boolean isEmpty(){
        return students.isEmpty();
    }

    public boolean idExists(int id){
        return students.containsKey(id);
    }
}
