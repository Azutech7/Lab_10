/**
 * A FullTime employee with with a name, year of hire, ID number, and a salary
 * 
 * @author Mason Heuberger, mheuberger@student.sdccd.edu
 * @version 1.0
 * @since 2026-12-05
 */
public class FullTime extends Employee {
    private double salary;

    /**
     * Creates a FullTime employee with placeholder information
     */
    public FullTime() {
        super();

        salary = 0.;
    }

    /**
     * Creates a FullTime employee with a custom name, year of hire, ID number, and salary
     * 
     * @param inName name of Person
     * @param inHireYear year of hire of Employee
     * @param inIdNum ID number of Employee
     * @param inSalary salary of FullTime employee
     */
    public FullTime(String inName, int inHireYear, String inIdNum, double inSalary) {
        super(inName, inHireYear, inIdNum);

        salary = inSalary;
    }

    /**
     * Returns the salary of the FullTime employee
     * 
     * @return FullTime employee's salary
     */
    public double getSalary() {
        return salary;
    }

    /**
     * Sets the salary of the FullTime employee
     * 
     * @param inSalary salary of the Employee
     */
    public void setSalary(double inSalary) {
        salary = inSalary;
    }

    /**
     * Gives the FullTime employee a raise to their salary
     * 
     * @param salaryIncrease amount to increase the FullTime employee's salary by
     */
    public void giveRaise(double salaryIncrease) {
        salary += salaryIncrease;
    }

    /**
     * Returns a formatted String with the FullTime employee's:
     * name, ID number, year of hire, and salary
     * 
     * @return the formatted String
     */
    @Override
    public String toString() {
        String str = super.toString();
        str += "\nSalary: $%,.2f".formatted(salary);

        return str;
    }
}