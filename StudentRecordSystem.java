import java.util.*;

class Student {
    String name;
    String rollNum;
    int marks;

    public Student(String name, String rollNum, int marks) {
        this.name = name;
        this.rollNum = rollNum;
        this.marks = marks;
    }

    public String getName() { return name; }
    public String getRollNum() { return rollNum; }
    public int getMarks() { return marks; }

    @Override
    public String toString() {
        return "RollNo: " + rollNum + ", Name: " + name + ", Marks: " + marks;
    }
}

public class StudentRecordSystem {
    ArrayList<Student> al = new ArrayList<>();
    HashMap<String, Student> hm = new HashMap<>();
    Stack<Student> st = new Stack<>();
    HashSet<String> hs = new HashSet<>();
    Scanner sc = new Scanner(System.in);

    public void addStudent() {
        System.out.print("Enter Roll Number: ");
        String roll = sc.nextLine();

        if (hs.contains(roll)) {
            System.out.println("Student with this roll number already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks: ");
        int marks;
        try {
            marks = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid marks input.");
            return;
        }

        Student s = new Student(name, roll, marks);
        al.add(s);
        hm.put(roll, s);
        hs.add(roll);
        st.push(s);

        System.out.println("Student added successfully.");
    }

    public void searchStudent() {
        System.out.print("Enter Roll Number to Search: ");
        String roll = sc.nextLine();
        Student s = hm.get(roll);

        if (s != null) {
            System.out.println("Student Found: " + s);
        } else {
            System.out.println("Student not found.");
        }
    }

    public void deleteStudent() {
        System.out.print("Enter Roll Number to Delete: ");
        String roll = sc.nextLine();

        Student s = hm.get(roll);
        if (s != null) {
            al.remove(s);
            hm.remove(roll);
            hs.remove(roll);
            System.out.println("Student deleted.");
        } else {
            System.out.println("Student not found.");
        }
    }

    public void sortStudentsByMarks() {
        al.sort(Comparator.comparingInt(Student::getMarks));
        System.out.println("Students sorted by marks:");
        displayAll();
    }

    public void sortStudentsByName() {
        al.sort(Comparator.comparing(Student::getName));
        System.out.println("Students sorted by name:");
        displayAll();
    }

    public void displayAll() {
        if (al.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        for (Student s : al) {
            System.out.println(s);
        }
    }

    public void menu() {
        while (true) {
            System.out.println(" --- Student Record Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Display All");
            System.out.println("5. Sort by Marks");
            System.out.println("6. Sort by Name");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 7.");
                continue;
            }

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    searchStudent();
                    break;
                case 3:
                    deleteStudent();
                    break;
                case 4:
                    displayAll();
                    break;
                case 5:
                    sortStudentsByMarks();
                    break;
                case 6:
                    sortStudentsByName();
                    break;
                case 7:
                    System.out.println("Exiting... Thank you!");
                    return;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
    }

    public static void main(String[] args) {
        StudentRecordSystem srs = new StudentRecordSystem();
        srs.menu();
    }
}