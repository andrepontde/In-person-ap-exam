package nci.advanced_programming.inpersonproject.models;

import java.util.ArrayList;
import java.util.HashSet;

public class Event {
    private int eventID;
    private String description, date, title, location, category;
    private HashSet<Integer> studentList;
    

    public Event(int eventID, String description, String date, String title, String location, String category){
        studentList = new HashSet<>();
        this.eventID = eventID;
        this.title = title;
        this.category = category;
        this.location = location;
        this.description = description;
        this.date = date;
    }

    //Setters

    public void setEventID(int eventID){
        this.eventID = eventID;
    }
    public void setDescription(String description){
        this.description = description;
    }
    public void setDate(String date){
        this.date = date;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public void setCategory(String category) {
        this.category = category;
    }

    //Getters

    public int getEventID(){
        return eventID;
    }
    public String getDescription(){
        return description;
    }
    public String getDate(){
        return date;
    }
    public String getTitle() {
        return title;
    }
    public String getLocation() {
        return location;
    }
    public String getCategory() {
        return category;
    }   

    //HashSet operations

    public int addStudent(int id){
        if(studentList.contains(id)){
            return 401;
        }else{
            studentList.add(id);
            return 201;
        }
        
    }

    public int removeStudent(int id){
        if(studentList.contains(id)){
            studentList.remove(id);
            return 201;
        }else{
            return 404;
        }
    }

    public ArrayList<Integer> getRegistrations(){
        
        if(!studentList.isEmpty()){
            return new ArrayList<>(studentList);
        }else{
            return null;
        }
    }   

    public boolean isRegistered(int id){
        return studentList.contains(id);
    }
    
}
