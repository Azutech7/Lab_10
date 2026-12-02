public class Employee extends Person {
    private int hireYear;
    private String idNum;

    public Employee() {
        super();

        hireYear = 0;
        idNum = "Onboarding";
    }

    public Employee(String inName, int inHireYear, String inIdNum) {
        super(inName);

        hireYear = inHireYear;
        idNum = inIdNum;
    }

    public boolean equals(Object o) {
        if (o instanceof Employee)
            return idNum != null && idNum.equalsIgnoreCase( ((Employee)o).getIdNum() );
        return false;
    }

    public int getServiceYears() {
        return hireYear - CURRENT_YEAR;
    }

    public int getHireYear() {
        return hireYear;
    }

    public String getIdNum() {
        return idNum;
    }

    public void setHireYear(int inHireYear) {
        hireYear = inHireYear;
    }

    public void setIdNum(String inIdNum) {
        idNum = inIdNum;
    }

    public String toString() {
        String str = super.toString();
        str += "\nID Number: "+idNum;
        str += "\nYear Hired: "+hireYear+" Years of Service: "+getServiceYears();

        return str;
    }
}