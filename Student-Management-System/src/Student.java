public class Student {

    //data hiding
    private String stuID;
    private String name;
    private String department;
    private double marks;

    //constructors
    public Student(String stuID, String name, String department, double marks){
        this.stuID = stuID;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    public Student(String stuID, String name) {
        this(stuID, name, "Not assigned", 0.0);
    }

    public Student(String stuID, String name, String department) {
        this(stuID, name, department, 0.0);
    }

    public Student(String stuID, String name, double marks) {
        this(stuID, name, "Not assigned", marks);
    }


    //getter methods
    public String getStuID(){
        return stuID;
    }
    public String getName() {
        return name;
    }
    public String getDepartment(){
        return department;
    }
    public double getMarks() {
        return marks;
    }


    //setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "ID: " + stuID + " | Name: " + name + " | Dept: " + department + " | Marks: " + marks;
    }

}
