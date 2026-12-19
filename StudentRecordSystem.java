import java.util.Scanner;

// (a) Custom class with instance attributes and a conditional method
class Student {
    private String id;
    private String name;
    private int marks;

    public Student(String id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String getId()   { return id; }
    public String getName() { return name; }
    public int getMarks()   { return marks; }

    // Selection statements evaluate the input parameter and decide the outcome
    public String determineGrade(int score) {
        if (score < 0 || score > 100) {
            return "Invalid marks";
        } else if (score >= 80) {
            return "Distinction";
        } else if (score >= 60) {
            return "Credit";
        } else if (score >= 50) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    public void display() {
        System.out.printf("%-6s %-16s %5d   %s%n",
                id, name, marks, determineGrade(marks));
    }
}

public class StudentRecordSystem {

    // (c) Lookup: returns the matching object, or null if not found
    public static Student findById(Student[] list, String targetId) {
        for (int i = 0; i < list.length; i++) {
            if (list[i].getId().equalsIgnoreCase(targetId)) {
                return list[i];
            }
        }
        return null;
    }

    public static void main(String[] args) {
        // (b) Several objects stored in an array
        Student[] students = {
            new Student("S001", "Aisha Nakato", 85),
            new Student("S002", "Brian Okello", 62),
            new Student("S003", "Carol Atim", 48),
            new Student("S004", "David Mugisha", 55),
            new Student("S005", "Esther Namatovu", 91)
        };

        // (b) Traverse and print every record
        System.out.println("=== ALL STUDENT RECORDS ===");
        System.out.printf("%-6s %-16s %5s   %s%n", "ID", "Name", "Marks", "Grade");
        for (Student s : students) {
            s.display();
        }

        // (d) Condition-driven menu loop
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Display all records");
            System.out.println("2. Search student by ID");
            System.out.println("3. Count students who passed");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();                       // clear leftover newline

            switch (choice) {
                case 1:
                    for (Student s : students) {
                        s.display();
                    }
                    break;
                case 2:
                    System.out.print("Enter student ID: ");
                    String target = sc.nextLine();
                    Student found = findById(students, target);
                    if (found != null) {
                        System.out.println("Record found:");
                        found.display();
                    } else {
                        System.out.println("Student " + target + " not found.");
                    }
                    break;
                case 3:
                    int passes = 0;
                    for (Student s : students) {
                        if (s.getMarks() >= 50) {
                            passes++;
                        }
                    }
                    System.out.println("Students who passed: " + passes);
                    break;
                case 0:
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        } while (choice != 0);                   // exit condition

        sc.close();
    }
}
