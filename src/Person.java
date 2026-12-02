public class Person {
    private String name;

    public static final int CURRENT_YEAR = 2026;

    public Person() {
        name = "No name yet";
    }

    public Person(String inName) {
        name = inName;
    }

    public String getName() {
        return name;
    }

    public void setName(String inName) {
        name = newName;
    }

    public String toString() {
        return "Name: "+name;
    }

    public void print() {
        System.out.print(this);
    }

    public void println() {
        System.out.println(this);
    }
}