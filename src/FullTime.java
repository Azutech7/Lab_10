public class FullTime extends Employee {
    private double salary;

    public FullTime() {
        super();

        salary = 0.;
    }

    public FullTime(String inName, int inHireYear, String inIdNum, double inSalary) {
        super(inName, inHireYear, inIdNum);

        salary = inSalary;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double inSalary) {
        salary = inSalary;
    }

    public void giveRaise(double salaryIncrease) {
        salary += salaryIncrease;
    }

    public String toString() {
        String str = super.toString();
        str += "\nSalary: $%,.2f".formatted(salary);

        return str;
    }
}