package LT01_EduCareer;

public class Lecturer extends Staff {
    public int teachingHours;

    public Lecturer() {

    }

    public Lecturer(int id, String name, double baseSalary, int teachingHours) {
        super(id, name, baseSalary);
        this.teachingHours = teachingHours;
    }

    @Override
    public void calculateTotalSalary() {
        System.out.println("Total Salary: "+(baseSalary + teachingHours * 200000));
    }

    @Override
    public void displayData() {
        super.displayData();
        System.out.println("Teaching hours: " + teachingHours);
        calculateTotalSalary();
    }




}
