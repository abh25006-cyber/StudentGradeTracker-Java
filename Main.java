import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        manager.loadFromFile();
        int choice;
        do{
            System.out.println("\n==== Student Grade Tracker ====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Students");
            System.out.println("4. Average Marks");
            System.out.println("5. Highest Marks");
            System.out.println("6. Lowest Marks");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();
                    Student student = new Student(id, name, marks);
                    manager.addStudent(student);
                    manager.saveToFile();
                    System.out.println("Student added successfully.");
                    break;
                case 2:
                    manager.displayStudents();
                    break;
                case 3:
                    System.out.print("Enter Student ID to Search: ");
                    int searchID = sc.nextInt();
                    Student found = manager.searchStudent(searchID);
                    if (found != null) {
                        System.out.println("Student Found");
                        System.out.println("ID: " + found.getId());
                        System.out.println("Name: " + found.getName());
                        System.out.println("Marks: " + found.getMarks());
                        System.out.println("Grade: " + found.getGrade());
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;
                case 4:
                    System.out.println("Average Marks: " + manager.getAverageMarks());
                    break;
                case 5:
                    System.out.println("Highest Marks: " + manager.getHighestMarks());
                    break;
                case 6:
                    System.out.println("Lowest Marks: " + manager.getLowestMarks());
                    break;
                case 7:
                    manager.saveToFile();
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice! Please try again.");
                    }
        }
        while (choice != 7);
        sc.close();
    }
}
    
       
        