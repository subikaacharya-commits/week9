package week9;


/**
 * Write a description of class person here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
class Person {
    int id;
    String name;
    double basicSalary;
    static String collegeName = "Happy College";
    Person(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }
    double calculateAnnualSalary() {
        return basicSalary * 12;
    }
}