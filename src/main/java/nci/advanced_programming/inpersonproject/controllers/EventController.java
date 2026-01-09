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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nci.advanced_programming.inpersonproject.models.Event;
import nci.advanced_programming.inpersonproject.services.EventService;

@RestController
public class EventController {
    EventService eService = new EventService();
// ✔ POST /events
// - Create new event
// - Return 201 Created
// - Error if eventId already exists
    @PostMapping("/events")
    public ResponseEntity<Event> createEvent(@RequestBody Event event){
        Event newEvent = eService.createEvent(event);
        if (newEvent != null){
            return ResponseEntity.status(HttpStatus.CREATED).body(newEvent);
        }

        return ResponseEntity.status(HttpStatus.CONFLICT).build();

    }
// ✔ GET /events
// - Return all events
// - Must support filtering via query parameters, e.g.:
// - /events?category=Workshop
// - /events?year=2026

    @GetMapping("/events")
    public ResponseEntity<ArrayList<Event>> getEvents(
        @RequestParam(required = false) String category,
        @RequestParam(required = false) String location) {
        
        // If no filters provided, return all events
        if (category == null && location == null) {
            ArrayList<Event> allEvents = eService.getEvents();
            return ResponseEntity.ok(allEvents);
        }
        
        // Filter by category if provided
        if (category != null) {
            ArrayList<Event> filtered = eService.getEventsByCategory(category);
            return ResponseEntity.ok(filtered);
        }
        
        // Filter by location if provided
        if (location != null) {
            ArrayList<Event> filtered = eService.getEventsByLocation(location);
            return ResponseEntity.ok(filtered);
        }
        
        return ResponseEntity.ok(new ArrayList<>());
    }

    // @GetMapping("/events")
    // public ResponseEntity<ArrayList<Event>> getEvents(){
    //     ArrayList<Event> allEvents = eService.getEvents();
    //     return ResponseEntity.ok(allEvents);
    // }

    // @GetMapping("/events/{filter}/{object}")
    // public ResponseEntity<ArrayList<Event>> getfilteredEvents(@PathVariable String filter, @PathVariable String object){
    //     ArrayList<Event> filteredEvents;
    //     if (filter.equalsIgnoreCase("location")) {
    //         filteredEvents = eService.getEventsByLocation(object);
    //     }else{
    //         filteredEvents = eService.getEventsByCategory(object);
    //     }
        
    //     return ResponseEntity.ok(filteredEvents);
    // }

// ✔ GET /events/{eventId}
// - Return event details
// - If not found → 404 Not Found

    @GetMapping("/events/{eventId}")
    public ResponseEntity<Event> getEventById(@PathVariable int eventId){
        Event currEvent = eService.getEventbyId(eventId);
        if(currEvent != null){
            return ResponseEntity.ok(currEvent);
        }

        return ResponseEntity.notFound().build();
    }
// ✔ PUT /events/{eventId}
// - Update event
// - If not found → 404 Not Found

    @PutMapping("/events/{eventId}")
    public ResponseEntity<Event> updateEvent(@PathVariable int eventId, @RequestBody Event event){
        Event updatedEvent = eService.updateEvent(eventId, event);
        if(updatedEvent != null){
            return ResponseEntity.ok(updatedEvent);
        }

        return ResponseEntity.notFound().build();
    }

// ✔ DELETE /events/{eventId}
// - Delete event
// - Remove all registrations linked to this event
// - If not found → 404 Not Found

    @DeleteMapping("/events/{eventId}")
    public ResponseEntity<Event> deleteEvent(@PathVariable int eventId){
        Event deletedEvent = eService.removeEvent(eventId);
        if (deletedEvent != null){
            return ResponseEntity.ok(deletedEvent);
        }

        return ResponseEntity.notFound().build();
    }
 
}
