package nci.advanced_programming.inpersonproject.services;
import java.util.ArrayList;
import java.util.HashMap;

import nci.advanced_programming.inpersonproject.models.Event;

public class EventService {
    private static HashMap<Integer, Event> events = new HashMap<>();

    public EventService() {
        //add example events
    }

    //create event
    public Event createEvent(Event event){
        if(events.containsKey(event.getEventID())){
            return null;
        }
        events.put(event.getEventID(), event);
        return event;
    }

    //get event by id
    public Event getEventbyId(int id){
        if(!events.containsKey(id)){
            return null;
        }

        return events.get(id);
    }

    //get event by filter (category, location)
    public ArrayList<Event> getEventsByCategory(String category){
        ArrayList<Event> eByCategory = new ArrayList<>(); 
        events.values().forEach(ev -> {
            if(ev.getCategory().equals(category)){
            eByCategory.add(ev);
            }
        });
        return eByCategory;
    } 
    public ArrayList<Event> getEventsByLocation(String location){
        ArrayList<Event> eByLocation = new ArrayList<>(); 
        events.values().forEach(ev -> {
            if(ev.getLocation().equals(location)){
            eByLocation.add(ev);
            }
        });
        return eByLocation;
    } 

    public ArrayList<Event> getEvents(){
        ArrayList<Event> allEvents = new ArrayList<>();

        events.values().forEach(ev -> allEvents.add( ev));

        return  allEvents;
    }

    //Update an event
    public Event updateEvent(int id, Event event){
        if(!events.containsKey(id)){
            return null;
        }

        events.put(event.getEventID(), event);
        return event;
    }


    //delete an event
    public Event removeEvent(int id){
        if(!events.containsKey(id)){
            return null;
        }
        if(events.isEmpty()){
            return new Event(-1, "empty list", "", "", "", "");
        }
        Event delEvent = events.get(id);
        events.remove(id);
        return delEvent;
    }

    //Utility
    public boolean idExists(int id){
        return events.containsKey(id);
    }
}
