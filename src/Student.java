public class Student {
    private int id;
    private String name;
    private String grade;
    public Student(int id, String name, String grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }
    public int getId(){
        return this.id;
    }
    public String toString(){
        return "Student with id "+this.id+" and name "+this.name+" has grade "+this.grade;
    }
}
