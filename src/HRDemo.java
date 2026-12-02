public class HRDemo {
    public static void main(String args[]) {
        FullTime fred = new Fulltime("Flinstone, Fred", 2013, "BR-1", 75000.1234);

        Adjunct barney = new Adjunct("Rubble, Barney", 2014, "BR-2", 320, 60.55);

        FullTime wilma = new FullTime();
        wilma.setName("Flintstone, Wilma");
        wilma.setIdNum("BR-3");
        wilma.setHireYear(2016);
        wilma.setSalary(78123.2468);

        Employee betty = new Employee("Rubble, Betty", 2020, "BR-4");

        FullTime wilma2 = new FullTime("Slate, Wilma", 2016, "BR-3", 78123.2468);


        Employee[] staff = {fred, barney, wilma, betty, wilma2};

        for (int i = 0; i < staff.length; i++)
            System.out.println("Employee"+(i+1)+"\n"+staff[i]);
        
        if (wilma.equals(wilma2))
            wilma.setName(wimla2.getName());
        

        Employee[] staff2 = {fred, barnet, wilma, betty};

        for (int i = 0; i < staff.length; i++)
            System.out.println("Employee"+(i+1)+"\n"+staff[i]);
    }
}