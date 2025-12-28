package entities;

public abstract class Human {
    protected int age;
    protected String name;
    protected boolean isMale;

    public Human(int age, String name, boolean isMale) {
        this.age = age;
        this.name = name;
        this.isMale = isMale;
    }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public boolean isMale() { return isMale; }
    public void setMale(boolean isMale) { this.isMale = isMale; }

    public void introduce() {
        String gender = isMale ? "male" : "female";
        System.out.println("Hello, I'm " + name + ", " + age + " years old, " + gender + ".");
    }

    public void celebrateBirthday() {
        age++;
        System.out.println(name + " celebrates birthday! Now " + age + " years old.");
    }

    public abstract void showLifeStatus();
}