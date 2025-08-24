package sort;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        // Adding 10 student objects
        System.out.println("Enter details for 10 students:");
        for (int i = 0; i < 10; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");
            System.out.print("Enter Roll No: ");
            int rollno = scanner.nextInt();
            scanner.nextLine(); 
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Address: ");
            String address = scanner.nextLine();

            students.add(new Student(rollno, name, address));
        }

        System.out.println("Original List:");
        for (Student s : students) {
            System.out.println(s);
        }

        // Sort by Roll No
        System.out.println("\n--- Students Sorted by Roll No ---");
        CompareSort.selectionSort(students, new StudentRollnoComparator());
        for (Student s : students) {
            System.out.println(s);
        }

        // Sort by Name
        System.out.println("\n--- Students Sorted by Name ---");
        CompareSort.selectionSort(students, new StudentNameComparator());
        for (Student s : students) {
            System.out.println(s);
        }
        
        scanner.close();
        
    }
}