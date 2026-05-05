package LT01_EduCareer;

public abstract class Staff {
    public int id;
    public String name;
    public double baseSalary;

    public Staff()
    {

    }
    public Staff(int id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public abstract void calculateTotalSalary();

    public void displayData()
    {
        System.out.println("Staff ID: " + id);
        System.out.println("Staff Name: " + name);
        System.out.println("Staff Base Salary: " + baseSalary);
    }

    public void updateInfo(String name, double baseSalary)
    {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    
}
