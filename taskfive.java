
import java.io.File; // added for reading input file
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class taskfive {

    public static String gradecalc(double percentage) { // method was created to calculate percentage.

        if (percentage>=90) {
            
            return "A+";
        }
        else if (percentage>=80) {
            
            return "A";
        }
        else if (percentage>=70) {
            
            return "B";
        }
        else if (percentage>=60) {
            
            return "C";
        }
        else {
            
            return "F";
        }
    }

    public static void main(String[] args) {

        try { //try used to handle exceptions

            Scanner insert = new Scanner(new File("student.txt")); // reads student data from text file

            PrintWriter writer = new PrintWriter("report.txt"); // creates a text file

            writer.println("Student Report"); //title of report text file
            writer.println();

            // reads student records until the end of file
            while (insert.hasNextLine()) {

                String line = insert.nextLine();

                if (line.trim().isEmpty()) {
                    continue;
                }

                // student name and marks is seperated here
                String[] data = line.split(",");

                if (data.length != 2) {
                    System.out.println("Invalid record: " +line);
                    continue;
                }

                String name = data[0].trim();

                try { // handles non-numeric marks

                    double marks = Double.parseDouble(data[1].trim());

                    if (marks < 0 || marks > 100) {
                        System.out.println("Invalid marks for "+name);
                        continue;
                    }

                    double percentage = marks;

                    String grade = gradecalc(percentage); //method is called

                    writer.println("Student Name: "+name);
                    writer.println("Marks: "+marks);
                    writer.println("Percentage: "+percentage+"%");
                    writer.println("Grade: "+grade);
                    writer.println();

                }
                catch (NumberFormatException e) {
                    System.out.println("Non-numeric marks for "+name);
                }
            }

            insert.close();
            writer.close();

            System.out.println("\nReport generated successfully!");
            System.out.println("Check report.txt");

        }
        //what to do if exception occurs
        catch (FileNotFoundException e) {
            System.out.println("Error: File could not be found or created.");
        }
    }
}
