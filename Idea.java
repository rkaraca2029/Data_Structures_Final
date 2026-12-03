/*
 * COM 212 Final Project - Cy, Becker, Tyler, Rowan
 *
 * An Idea is one thought a student turned in to the think tank.
 * Each idea has a unique idea number (handed out by the system),
 * the SSN of the student who submitted it, a short description,
 * and a rating from 0 to 100 that our executive team gives it.
 *
 * The same Idea object is shared by several data structures at once
 * (the student's queue, the idea heap, and the master idea list),
 * so removing it from one of them never removes it from the others.
 */

import java.io.Serializable; // lets us save Idea objects to a file

public class Idea implements Serializable {

    private static final long serialVersionUID = 1L; // version tag used by Java serialization

    public static final int MAX_DESCRIPTION_LENGTH = 100; // longest description we accept (must be at least 20)

    private int ideaNumber;     // unique number for this idea (1, 2, 3, ...)
    private int submitterSSN;   // four digit SSN of the student who submitted it
    private String description; // short text describing the idea
    private int rating;         // score from 0 to 100 given by the executives

    // Builds a new idea with all of its information filled in
    public Idea(int ideaNumber, int submitterSSN, String description, int rating) {
        this.ideaNumber = ideaNumber;     // store the idea number
        this.submitterSSN = submitterSSN; // store who submitted it
        this.description = description;   // store the idea text
        this.rating = rating;             // store the score
    }

    // Returns the unique idea number
    public int getIdeaNumber() {
        return ideaNumber; // hand back the number
    }

    // Returns the SSN of the student who submitted this idea
    public int getSubmitterSSN() {
        return submitterSSN; // hand back the SSN
    }

    // Returns the text of the idea
    public String getDescription() {
        return description; // hand back the description
    }

    // Returns the idea's rating (0 - 100)
    public int getRating() {
        return rating; // hand back the score
    }

    // Decides if this idea is "better" than another one.
    // A higher rating wins; if the ratings tie, the older idea (smaller number) wins.
    public boolean isBetterThan(Idea other) {
        if (this.rating != other.rating) {          // ratings are different
            return this.rating > other.rating;      // so the higher rating is better
        }
        return this.ideaNumber < other.ideaNumber;  // tie: the idea that came in first is better
    }

    // Gives a friendly one line summary of the idea for printing
    @Override
    public String toString() {
        return String.format("#%-4d  SSN %04d  Rating %3d  \"%s\"", // line up the columns neatly
                ideaNumber, submitterSSN, rating, description);      // fill in the values
    }
}
