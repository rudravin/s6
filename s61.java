class Employee {
    int Empid;
    String Empname;
    String Empdesignation;
    double Empsal;

    Employee(int id, String name, String designation, double salary) {
        this.Empid = id;
        this.Empname = name;
        this.Empdesignation = designation;
        this.Empsal = salary;
    }

    @Override
    public String toString() {
        return "Employee ID: " + Empid + "\n" +
               "Name: " + Empname + "\n" +
               "Designation: " + Empdesignation + "\n" +
               "Salary: " + Empsal;
    }
}

public class s61{
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Rushikesh", "Developer", 50000);
        Employee e2 = new Employee(102, "Sneha", "Manager", 75000);

        System.out.println(e1);
        System.out.println();
        System.out.println(e2);
    }
}
