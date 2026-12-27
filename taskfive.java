
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class taskfive {

    public static String gradecalc(double percentage) { // method was created to calculate percentage.

        if (percentage>=90) {
            System.out.println("Congratulations you got A+");
            return "A+";
        }
        else if (percentage>=80) {
            System.out.println("Congratulations you got A");
            return "A";
        }
        else if (percentage>=70) {
            System.out.println("Congratulations you got B");
            return "B";
        }
        else if (percentage>=60) {
            System.out.println("Congratulations you got C");
            return "C";
        }
        else {
            System.out.println("Failed! better luck next time.");
            return "F";
        }
    }

    public static void main(String[] args) {

        Scanner insert = new Scanner(System.in);

        try { //try used to handle exceptions

            PrintWriter writer = new PrintWriter("report.txt"); // creates a text file 

            writer.println("Student Report"); //title of report text file
            writer.println();

            System.out.print("Enter number of students: ");
            int n = insert.nextInt(); //num of students 
            insert.nextLine();

                for (int i = 1;i<= n;i++) {
                    System.out.println("\nStudent "+i);

                    System.out.print("Enter student's name: ");
                    String name = insert.nextLine();

                    System.out.print("Enter marks: ");
                    double marks = insert.nextDouble();
                    insert.nextLine();
                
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
          
            }
            writer.close();

            System.out.println("\nReport generated successfully!");
            System.out.println("Check report.txt");

        }
        //what to do if exception occurs 
        catch (FileNotFoundException e) {
        System.out.println("Error: File could not be created.");
        }
        insert.close();
    }
}
