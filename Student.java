import java.time.LocalDate;

public class Student {
    private String id;
    private String fullName;
    private LocalDate birthDate;
    private String major;
    private double gpa;
    private String className;

    public Student(String id, String fullName, LocalDate birthDate,String major,double gpa, String className){
        this.id = id;
        this.fullName = fullName;
        this.birthDate = birthDate;
        this.major = major;
        this.gpa = gpa;
        this.className = className;
    }
    public String getId(){ return id;}
    public String getFullName(){return fullName;}
    public LocalDate getBirthDate(){return birthDate;}
    public String getMajor(){return major;}
    public double getGpa(){return gpa;}
    public String getClassName(){return className;}
}
