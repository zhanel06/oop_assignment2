package entities;

public class Employee extends Human implements IWorkable, IStudyable {
    private String position;
    private float salary;
    private static int employeeCount = 0;
    private int hoursWorked;

    public Employee(int age, String name, boolean isMale, String position, float salary) {
        super(age, name, isMale);
        this.position = position;
        this.salary = salary;
        this.hoursWorked = 0;
        employeeCount++;
    }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public float getSalary() { return salary; }
    public void setSalary(float salary) { this.salary = salary; }
    public int getHoursWorked() { return hoursWorked; }
    public void setHoursWorked(int hoursWorked) { this.hoursWorked = hoursWorked; }
    public static int getEmployeeCount() { return employeeCount; }

    @Override
    public void introduce() {
        super.introduce();
        System.out.println("I work as a " + position + " and earn $" + salary + " per month.");
    }

    @Override
    public void showLifeStatus() {
        System.out.println(name + " is working as " + position + " and earning $" + salary);
    }

    @Override
    public void work() {
        hoursWorked += 8;
        System.out.println(name + " is working hard as a " + position + ". Total hours: " + hoursWorked);
    }

    @Override
    public void takeBreak() {
        System.out.println(name + " is taking a break from work.");
    }

    @Override
    public void study() {
        System.out.println(name + " is studying to improve skills for " + position + " position.");
    }

    @Override
    public void takeExam(String subject) {
        System.out.println(name + " is taking an exam in " + subject + " for professional development.");
    }
}