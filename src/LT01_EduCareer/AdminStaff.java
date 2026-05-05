package LT01_EduCareer;

public class AdminStaff extends Staff {
    public double bonus;

    public AdminStaff() {

    }

    public AdminStaff(int id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public void calculateTotalSalary() {
        System.out.println("Total Salary: " + (baseSalary + bonus));
    }

    @Override
    public void displayData() {
        super.displayData();
        System.out.println("Bonus: " + bonus);
        calculateTotalSalary();
    }



}
