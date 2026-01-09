package nci.advanced_programming.inpersonproject.controllers;

import java.util.ArrayList;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import nci.advanced_programming.inpersonproject.models.Student;
import nci.advanced_programming.inpersonproject.services.StudentService;

@RestController
public class StudentController {
    StudentService sService= new StudentService();
    // POST /students
    // - Create a new student
    // - Return 201 Created
    // - Error if studentId already exists
    @PostMapping("/students")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        Student createdStudent = sService.createStudent(student);
        if(createdStudent != null){
            return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
        }

        return ResponseEntity.status(HttpStatus.CONFLICT).build();
        
    }
    // ✔ GET /students
    // - Return list of all students (JSON)
    @GetMapping("/students")
    public ResponseEntity<ArrayList<Student>> getAllStudents(){
        ArrayList<Student> allStudents = sService.getStudentArray();
        return ResponseEntity.ok(allStudents);
    }

    // ✔ GET /students/{studentId}
    // - Return student details
    // - If not found → 404 Not Found

    @GetMapping("/students/{studentId}")
    public ResponseEntity<Student> getStudentById(@PathVariable int studentId){
        Student stud = sService.getStudentByID(studentId);
        if(stud != null){
            return ResponseEntity.ok(stud);
        }
        return ResponseEntity.notFound().build();
    }

    // ✔ PUT /students/{studentId}
    // - Update student details
    // - If not found → 404 Not Found

    @PutMapping("/students/{studentId}")
    public ResponseEntity<Student> updateStudent(@PathVariable int studentId, @RequestBody Student stud){
        Student editedStud = sService.editStudent(studentId, stud);
        if(editedStud != null){
            return ResponseEntity.ok(editedStud);
        }

        return ResponseEntity.notFound().build();
    }

    // ✔ DELETE /students/{studentId}
    // - Delete student
    // - Remove all registrations linked to this student
    // - If not found → 404 Not Found

    @DeleteMapping("/students/studentId")
    public ResponseEntity<Student> deleteStudent(@PathVariable int studentId){
        Student deletedStudent = sService.deleteStudent(studentId);
        if(deletedStudent == null){
            return ResponseEntity.notFound().build();
        }
        
        // TODO: Remove all registrations for this student
        return ResponseEntity.noContent().build();
    }

}







