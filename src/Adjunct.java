/**
 * An Adjunct employee with with a name, year of hire, ID number, hourly rate, and amount of hours worked
 * 
 * @author Mason Heuberger, mheuberger@student.sdccd.edu
 * @version 1.0
 * @since 2026-12-05
 */
public class Adjunct extends Employee {
    private double hours, hrRate;

    /**
     * Creates an Adjunct employee with placeholder information
     */
    public Adjunct() {
        super();

        hours = hrRate = 0.;
    }

    /**
     * Creates an Adjunct employee with a custom name, year of hire, ID number, and an hourly rate,
     * but with no hours worked yet
     * 
     * @param inName name of Person
     * @param inHireYear year of hire of Employee
     * @param inIdNum ID number of Employee
     * @param inHrRate hourly rate of Adjunct employee
     */
    public Adjunct(String inName, int inHireYear, String inIdNum, double inHrRate) {
        super(inName, inHireYear, inIdNum);

        hours = 0.;
        hrRate = inHrRate;
    }

    /**
     * Creates an Adjunct employee with a custom name, year of hire, ID number, hours worked, and an hourly rate
     * 
     * @param inName name of Person
     * @param inHireYear year of hire of Employee
     * @param inIdNum ID number of Employee
     * @param inHours amount of hours worked by Adjunct employee
     * @param inHrRate hourly rate of Adjunct employee
     */
    public Adjunct(String inName, int inHireYear, String inIdNum, double inHours, double inHrRate) {
        super(inName, inHireYear, inIdNum);

        hours = inHours;
        hrRate = inHrRate;
    }

    /**
     * Returns the Adjunct employee's salary calculated by
     * multiplying their hours worked and their hourly rate
     * 
     * @return Adjunct employee's calculated salary
     */
    public double getSalary() {
        return hours * hrRate;
    }

    /**
     * Returns the amount of hours the Adjunct employee has worked
     * 
     * @return amount of hours the Adjunct employee has worked
     */
    public double getHours() {
        return hours;
    }

    /**
     * Returns the hourly rate of the Adjunct employee
     * 
     * @return hourly rate of the Adjunct employee
     */
    public double getHrRate() {
        return hrRate;
    }

    /**
     * Sets the amount of hours the Adjunct employee has worked
     * 
     * @param inHours amount of hours the Adjunct employee has worked
     */
    public void setHours(double inHours) {
        hours = inHours;
    }

    /**
     * Sets the hourly rate of the Adjunct employee
     * 
     * @param inHrRate hourly rate of the Adjunct employee
     */
    public void setHrRate(double inHrRate) {
        hrRate = inHrRate;
    }

    /**
     * Adds hours to the amount of hours the Adjunct employee has worked
     * 
     * @param hoursWorked hours the Adjunct employee has worked
     */
    public void addHours(double hoursWorked) {
        hours += hoursWorked;
    }

    /**
     * Gives the Adjunct employee a raise to their hourly rate
     * 
     * @param rateIncrease amount to increase the Adjunct employee's hourly rate by
     */
    public void giveRaise(double rateIncrease) {
        hrRate += rateIncrease;
    }

    /**
     * Returns a formatted String with the Adjunct employee's:
     * name, ID number, year of hire, amount of hours worked, hourly rate, and calculated salary
     * 
     * @return the formatted String
     */
    @Override
    public String toString() {
        String str = super.toString();
        str += "\nHours: "+hours+", Hourly Rate: "+hrRate+", and Salary: $%,.2f".formatted(getSalary());

        return str;
    }
}