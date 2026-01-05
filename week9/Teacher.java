package week9;


/**
 * Write a description of class g here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
class Teacher extends Person {
    String subject;
    double bonus;

    Teacher(int id, String name, double basicSalary, String subject, double bonus) {
        super(id, name, basicSalary); 
        this.subject = subject;
        this.bonus = bonus;
    }

    @Override
    double calculateAnnualSalary() {
        return super.calculateAnnualSalary() + bonus;
    }
}