package week9;


/**
 * Write a description of class MainclassPayroll here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MainclassPayroll{
    public static void main(String[] args) {
        PermanentEmployee pEmp =new PermanentEmployee(101, "Subika", 30000, 5000, 3000);

        System.out.println("---- Permanent Employee ----");
        pEmp.displayEmployee();
        System.out.println("Total Salary: " + pEmp.calculateTotalSalary());

        System.out.println();
        ContractEmployee cEmp =new ContractEmployee(102, "Sita", 1000, 20);

        System.out.println("---- Contract Employee ----");
        cEmp.displayEmployee();
        System.out.println("Total Salary: " + cEmp.calculateTotalSalary());
    }
}