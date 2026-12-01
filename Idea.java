//Cy, Tyler, Rowan, Becker
//COM 212 - Professor Parker
//Final Project - Think Tank
//Idea: one idea submitted by a student. A single Idea object is shared by the
//student's IdeaQueue, the IdeaHeap, and the IdeaList, so removing it from one
//structure does not remove it from the others.

import java.io.Serializable;


public class Idea implements Serializable {
    private static final long serialVersionUID = 1L; //This is a unique identifier for the class, used during serialization to verify that the sender and receiver 
    // of a serialized object have loaded classes for that object that are compatible with respect to serialization.

    public static final int MAX_TEXT_LENGTH = 100; //longest idea description we allow

    private String lastName;
    private String studentEmail;
    private int ideaNumber; //unique number assigned by the system (1, 2, 3, ...)
    private int ssn;        //SSN of the student who submitted it
    private String text;    //short description of the idea
    private int rating;     //score from 0 to 100 given by the executive team

    //Constructor: builds an idea with all of its information filled in.
    public Idea(String lastName, String studentEmail,int ideaNumber, int ssn, String text, int rating) {
        this.lastName = lastName;
        this.studentEmail = studentEmail;
        this.ideaNumber = ideaNumber;
        this.ssn = ssn;
        this.text = text;
        this.rating = rating;
    }

    public String getLastName(){
        return lastName;
    }
    
    public String getStudentEmail(){
        return studentEmail;
    }

    //Returns the idea's unique number.
    public int getIdeaNumber() {
        return ideaNumber;
    }

    //Returns the SSN of the student who submitted the idea.
    public int getSsn() {
        return ssn;
    }

    //Returns the idea's text description.
    public String getText() {
        return text;
    }

    //Returns the idea's rating (0-100).
    public int getRating() {
        return rating;
    }

    //Returns a one-line summary of the idea for printing to the screen.
    public String toString() {
        return "Idea #" + ideaNumber + " | rating " + rating + " | SSN " + String.format("%04d", ssn) + " | " + text;
    }
}
