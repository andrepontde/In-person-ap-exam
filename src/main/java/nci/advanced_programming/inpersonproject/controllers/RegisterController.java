package nci.advanced_programming.inpersonproject.controllers;

import java.util.ArrayList;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import nci.advanced_programming.inpersonproject.models.Event;
import nci.advanced_programming.inpersonproject.models.Student;
import nci.advanced_programming.inpersonproject.services.EventService;
import nci.advanced_programming.inpersonproject.services.StudentService;

@RestController
public class RegisterController {
    StudentService sService = new StudentService();
    EventService eService = new EventService();
//  ✔ POST /events/{eventId}/registrations/{studentId}
// - Register student for event
// - Must check:
// - Student exists
// - Event exists
// - Registration not already present
// - Duplicate → 409 Conflict


//Buena alternativa al usar VOID!!!
    // @PostMapping("/events/{eventId}/registrations/{studentId}")
    // public ResponseEntity<Void> registerStudent(@PathVariable int eventId, @PathVariable int studentId){
    //     if(sService.idExists(studentId) && eService.idExists(eventId)){
    //         eService.getEventbyId(eventId).addStudent(studentId);
    //         return ResponseEntity.status(HttpStatus.CREATED).build();
    //     }

    //     return ResponseEntity.notFound().build();
    // }
    @PostMapping("/events/{eventId}/registrations/{studentId}")
    public ResponseEntity<String> registerStudent(@PathVariable int eventId, @PathVariable int studentId){
        if(sService.idExists(studentId) && eService.idExists(eventId)){
            eService.getEventbyId(eventId).addStudent(studentId);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        }

        if (!sService.idExists(studentId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
        }
        
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
    }




// ✔ GET /events/{eventId}/registrations
// - List all students registered for that event
// - If event not found → 404

    @GetMapping("/events/{eventId}/registrations")
    public ResponseEntity<ArrayList<Student>> getRegistrations(@PathVariable int eventId){
        Event currEvent = eService.getEventbyId(eventId);
        ArrayList studs = new ArrayList<>();
        if (currEvent == null || currEvent.getRegistrations() == null){
            return ResponseEntity.ok().body(studs);
        }
        currEvent.getRegistrations().forEach(sId -> {
            studs.add(sService.getStudentByID(sId));
        });
        return ResponseEntity.ok().body(studs);
        
    }


// ✔ GET /students/{studentId}/registrations
// - List all events a student is attending
// - If student not found → 404
    @GetMapping("/students/{studentId}/registrations")
    public ResponseEntity<ArrayList<Event>> getStudentEvents(@PathVariable int studentId){
        ArrayList<Event> studEvents = new ArrayList<>();
        if(!sService.idExists(studentId)){
            return ResponseEntity.notFound().build();
        }
        
        eService.getEvents().forEach(event -> {
            if (event.isRegistered(studentId)) {
                studEvents.add(event);
            }
        });

        return ResponseEntity.ok().body(studEvents);
    }

// ✔ DELETE /events/{eventId}/registrations/{studentId}
// - Remove registration
// - If not found → 404

    @DeleteMapping("/events/{eventId}/registrations/{studentId}")
    public ResponseEntity<Void> deleteRegistration(@PathVariable int eventId, @PathVariable int studentId){
        if(sService.idExists(studentId) && eService.idExists(eventId)){
            System.out.println("Reached 1");
            if (eService.getEventbyId(eventId).isRegistered(studentId)) {
            System.out.println("Reached 2");

                eService.getEventbyId(eventId).removeStudent(studentId);
                return ResponseEntity.noContent().build();  
            }

            return ResponseEntity.notFound().build();
        }
                    System.out.println("Reached 3");

        return ResponseEntity.notFound().build();
    }
}
