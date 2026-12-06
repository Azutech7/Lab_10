/**
 * An Employee with a name, year of hire, and an ID number
 * 
 * @author Mason Heuberger, mheuberger@student.sdccd.edu
 * @version 1.0
 * @since 2026-12-05
 */
public class Employee extends Person {
    private int hireYear;
    private String idNum;

    /**
     * Creates an Employee with placeholder information
     */
    public Employee() {
        super();

        hireYear = 0;
        idNum = "Onboarding";
    }

    /** 
     * Creates an Employee with a custom name, year of hire, and ID number
     * 
     * @param inName name of Person
     * @param inHireYear year of hire of Employee
     * @param inIdNum ID number of Employee
     */
    public Employee(String inName, int inHireYear, String inIdNum) {
        super(inName);

        hireYear = inHireYear;
        idNum = inIdNum;
    }

    /**
     * Checks if two given objects, intended to be Employees, have the same
     * ID number, therefor being equal / the same employee
     * 
     * @param o other object to compare
     * 
     * @return {@code true} if the Employees are the same; {@code false} otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (o instanceof Employee)
            return idNum != null && idNum.equalsIgnoreCase( ((Employee)o).idNum );
        return false;
    }

    /**
     * Calculates how many years the Employee has been working
     * 
     * @return years worked at the company
     */
    public int getServiceYears() {
        return CURRENT_YEAR - hireYear;
    }

    /**
     * Returns the year the Employee was hired
     * 
     * @return year the Employee was hired
     */
    public int getHireYear() {
        return hireYear;
    }

    /**
     * Returns the ID number of the Employee
     * 
     * @return ID number of the Employee
     */
    public String getIdNum() {
        return idNum;
    }

    /**
     * Sets the year the Employee was hired
     * 
     * @param inHireYear year the Employee was hired
     */
    public void setHireYear(int inHireYear) {
        hireYear = inHireYear;
    }

    /**
     * Sets the ID number of the Employee
     * 
     * @param inIdNum ID number of the Employee
     */
    public void setIdNum(String inIdNum) {
        idNum = inIdNum;
    }

    /**
     * Returns a formatted String with the Employee's:
     * name, ID number, and year of hire
     * 
     * @return the formatted String
     */
    @Override
    public String toString() {
        String str = super.toString();
        str += "\nID Number: "+idNum;
        str += "\nYear Hired: "+hireYear+", Years of Service: "+getServiceYears();

        return str;
    }
}