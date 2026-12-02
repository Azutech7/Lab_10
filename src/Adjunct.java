public class Adjunct extends Employee {
    private double hours, hrRate;

    public Adjunct() {
        super();

        hours = hrRate = 0.;
    }

    public Adjunct(String inName, int inHireYear, String inIdNum, double inHrRate) {
        super(inName, inHireYear, inIdNum);

        hours = 0.;
        hrRate = inHrRate;
    }

    public Adjunct(String inName, int inHireYear, String inIdNum, double inHours, double inHrRate) {
        super(inName, inHireYear, inIdNum);

        hours = inHours;
        hrRate = inHrRate;
    }

    public double getSalary() {
        return hours * hrRate;
    }

    public double getHours() {
        return hours;
    }

    public double getHrRate() {
        return hrRate;
    }

    public void setHours(double inHours) {
        hours = inHours;
    }

    public void setHrRate(double inHrRate) {
        hrRate = inHrRate;
    }

    public void addHours(double hoursWorked) {
        hours += hoursWorked;
    }

    public void giveRaise(double rateIncrease) {
        hrRate += rateIncrease;
    }

    public String toString() {
        String str = super.toString();
        str += "\nHours: "+hours+", Hourly Rate: "+hrRate+", and Salary: $%,.2f".formatted(getSalary());

        return str;
    }
}