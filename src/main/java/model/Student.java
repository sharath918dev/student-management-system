package model;
public class Student {
    private int id;
    private String name;
    private String email;
    private int age;
    private String course;

    public Student(int id,String name,String email,int age,String course)
    {
        this.id=id;
        this.name=name;
        this.email=email;
        this.age=age;
        this.course=course;
    }
    public Student(String name,String email,int age,String course)
    {
        this(0,name,email,age,course);
    }
    public int getId()
    {
        return id;
    }
    public String getName()
    {
        return name;
    }
    public String getEmail()
    {
        return email;
    }
    public int getAge()
    {
        return age;
    }public String getCourse()
    {
        return course;
    }
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                ", course='" + course + '\'' +
                '}';
    }
}
