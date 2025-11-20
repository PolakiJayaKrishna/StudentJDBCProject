public class Student {
    private int id;
    private  String name;
    private long regNo;
    private String section;
    private String department;
    private int marks;

    public Student(){}; //For JDBC..

    public Student(String name , long regNo , String section , String department , int marks){
        this.name = name;
        this.regNo = regNo;
        this.section = section;
        this.department = department;
        this.marks = marks;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getRegNo() {
        return regNo;
    }

    public void setRegNo(long regNo) {
        this.regNo = regNo;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", regNo=" + getRegNo() +
                ", section='" + getSection() + '\'' +
                ", department='" + getDepartment() + '\'' +
                ", marks=" + getMarks() +
                '}';
    }

}
