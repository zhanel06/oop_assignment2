import java.util.Scanner;
import entities.Employee;
import entities.Student;
import entities.IWorkable;
import entities.IStudyable;
import entities.Human;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== ASSIGNMENT 2 ===");

        System.out.println("\n=== Creating Employee with Scanner ===");
        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter gender (true=male, false=female): ");
        boolean isMale = scanner.nextBoolean();
        scanner.nextLine();

        System.out.print("Enter position: ");
        String position = scanner.nextLine();

        System.out.print("Enter salary: ");
        float salary = scanner.nextFloat();
        scanner.nextLine();

        Employee employee = new Employee(age, name, isMale, position, salary);
        employee.introduce();
        employee.setSalary(employee.getSalary() + 500);
        System.out.println("New salary: $" + employee.getSalary());

        Student student = new Student(20, "Alice", false, "Computer Science", 3.8f);
        student.introduce();
        student.setGpa(student.getGpa() + 0.2f);
        System.out.println("New GPA: " + student.getGpa());

        System.out.println("\n=== POLYMORPHISM ===");

        Employee emp1 = new Employee(28, "Sarah", false, "Manager", 3500);
        Human emp2 = new Employee(35, "John", true, "Developer", 4500);
        IWorkable emp3 = new Employee(40, "Bob", true, "Director", 6000);
        IStudyable emp4 = new Employee(32, "Alice", false, "Analyst", 4200);

        Student stu1 = new Student(20, "Mike", true, "CS", 3.8f);
        Human stu2 = new Student(22, "Emma", false, "Biology", 3.5f);
        IStudyable stu3 = new Student(21, "Tom", true, "Math", 4.0f);

        emp1.work();
        emp2.showLifeStatus();
        emp3.takeBreak();
        emp4.study();

        stu1.study();
        stu2.showLifeStatus();
        stu3.takeExam("Calculus");

        System.out.println("Student ID: " + stu1.getUniversityId());

        scanner.close();
    }
}