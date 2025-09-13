import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main{
    private static ArrayList<Student> students=new ArrayList<>();
    public static void addStudent(int id,String name,String grade){
        students.add(new Student(id,name,grade));
        System.out.println("Student added successfully");
    }
    public static void removeStudent(int id){
        boolean removed=false;
        for(int i=0;i<students.size();++i){
            if(students.get(i).getId()==id){
                students.remove(i);
                removed=true;
                System.out.println("Student with id: "+id+" successfully removed.");
                break;
            }
        }
        if(!removed){
            System.out.println("No student with id "+id+" exists");
        }
    }
    public static void displayStudents(){
        if(students.isEmpty()){
            System.out.println("No student to display.");
        }else{
            System.out.println("\n--- Student List ---");
            for(Student s:students){
                System.out.println(s);
            }
        }
    }
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int choice;
        do{
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Display Students");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice=in.nextInt();
            switch(choice){
                case 1:
                System.out.print("Enter ID: ");
                int id = in.nextInt();
                in.nextLine();
                System.out.print("Enter Name: ");
                String name = in.nextLine();
                System.out.print("Enter Grade: ");
                String grade = in.nextLine();
                addStudent(id, name, grade);
                break;
                case 2:
                    System.out.print("Enter ID to remove: ");
                    int removeId = in.nextInt();
                    removeStudent(removeId);
                    break;
                case 3:
                    displayStudents();
                    break;
                case 4:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");

            }
        }while (choice!=4);
        in.close();

    }
}