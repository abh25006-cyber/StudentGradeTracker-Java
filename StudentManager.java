import java.io.*;
import java.util.ArrayList;
public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();
    // Add Student
    public void addStudent(Student student) {
        students.add(student);
    }    
    // Display Students 
    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        for (Student s : students) {
            System.out.println("------------------------------");
            System.out.println("ID : " + s.getId());
            System.out.println("Name : " + s.getName());
            System.out.println("Marks : " + s.getMarks());
            System.out.println("Grade : " + s.getGrade());
        } 
       }
       // Average Marks 
       public double getAverageMarks() {
        if (students.isEmpty()) {
            return 0;
        } 
        double totalMarks = 0;
        for (Student s : students) {
            totalMarks += s.getMarks();
        }
        return totalMarks / students.size();
       }
       // Search Student by ID
       public Student searchStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;    
       }
       // Highest Marks 
       public double getHighestMarks() {
        if (students.isEmpty()) {
            return 0;
        }
        double highestMarks = students.get(0).getMarks();
        for (Student s : students) {
            if (s.getMarks() > highestMarks) {
                highestMarks = s.getMarks();
            }
        }
        return highestMarks;
       }
       // Lowest Marks
         public double getLowestMarks() {
          if (students.isEmpty()) {
                return 0;
          }
          double lowestMarks = students.get(0).getMarks();
          for (Student s : students) {
                if (s.getMarks() < lowestMarks) {
                 lowestMarks = s.getMarks();
                }
          }
          return lowestMarks;
         } public void saveToFile() {
            try {
                BufferedWriter writer = new BufferedWriter(new FileWriter("students.txt"));
                for (Student s : students) {
                    writer.write(s.getId() + "," + s.getName() + "," +s.getMarks());
                    writer.newLine();
                }
                writer.close();
            } catch (IOException e) {
                System.out.println("Error saving to file.");
            } 
         }
         public void loadFromFile() {
            try {
                BufferedReader reader = new BufferedReader(new FileReader("students.txt"));
                String line;
                while ((line = reader.readLine()) !=null) {
                 String[] data = line.split(",");
                 int id = Integer.parseInt(data[0]);
                 String name = data[1];
                 double marks = Double.parseDouble(data[2]);
                 students.add(new Student(id, name, marks));   
                }
                reader.close();
            } catch (IOException e) {
                //File not found on first run
            }
        }
    }

            
         



