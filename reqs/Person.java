/**
 * A simple Person with a name and the current year
 * 
 * @author Mason Heuberger, mheuberger@student.sdccd.edu
 * @version 1.0
 * @since 2026-12-05
 */
public class Person {
    private String name;

    /** Simulated representation of the current year */
    public static final int CURRENT_YEAR = 2026;

    /**
     * Creates a Person with a placeholder name
     */
    public Person() {
        name = "No name yet";
    }

    /**
     * Creates a Person with a custom name
     * 
     * @param inName name of person
     */
    public Person(String inName) {
        name = inName;
    }

    /**
     * Returns the name of the Person
     * 
     * @return name of the Person
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the Person to inName
     * 
     * @param inName new name for the Person
     */
    public void setName(String inName) {
        name = inName;
    }

    /**
     * Returns a formatted String with the Person's:
     * name
     * 
     * @return the formatted String
     */
    @Override
    public String toString() {
        return "Name: "+name;
    }

    /**
     * Prints the formatted String
     */
    public void print() {
        System.out.print(this);
    }

    /**
     * Prints the formatted String with a newline
     */
    public void println() {
        System.out.println(this);
    }
}