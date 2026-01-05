package week9;


/**
 * Write a description of class h here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SchoolApp {
    public static void main(String[] args) {

        Teacher t1 = new Teacher(1, "Subika", 30000, "Math", 20000);
        Staff s1 = new Staff(2, "Sumi", 160, 500);

        System.out.println("Teacher Annual Salary: " + t1.calculateAnnualSalary());
        System.out.println("Staff Salary: " + s1.calculateSalary());
        
        System.out.println("College Name: " + Person.collegeName);
    }
}