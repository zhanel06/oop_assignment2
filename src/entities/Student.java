package entities;

public final class Student extends Human implements IStudyable {
    private String major;
    private float gpa;
    private int coursesCompleted;
    private final String universityId = "STU-" + System.currentTimeMillis();

    public Student(int age, String name, boolean isMale, String major, float gpa) {
        super(age, name, isMale);
        this.major = major;
        this.gpa = gpa;
        this.coursesCompleted = 0;
    }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }
    public float getGpa() { return gpa; }
    public void setGpa(float gpa) { this.gpa = gpa; }
    public int getCoursesCompleted() { return coursesCompleted; }
    public void setCoursesCompleted(int coursesCompleted) { this.coursesCompleted = coursesCompleted; }
    public final String getUniversityId() { return universityId; }

    @Override
    public void introduce() {
        super.introduce();
        System.out.println("I'm studying " + major + " and my GPA is " + gpa + ".");
    }

    @Override
    public void showLifeStatus() {
        System.out.println(name + " is studying " + major + " with GPA: " + gpa);
    }

    @Override
    public void study() {
        coursesCompleted++;
        System.out.println(name + " is studying " + major + ". Completed courses: " + coursesCompleted);
    }

    @Override
    public void takeExam(String subject) {
        System.out.println(name + " is taking an exam in " + subject + ".");
        double score = 3.0 + Math.random() * 2.0;
        System.out.println("Exam score: " + String.format("%.1f", score));
    }
}