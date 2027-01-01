/*
    Store a student’s name, roll number, percentage,
    grade and pass status in suitable types, then print them.
 */

public class Problem01
{
    String name = "Sharwan Jung Kunwar";
    int roll_number = 54;
    double percentage = 4.0;
    String grade = "A+";
    boolean isPass = true;

    public void display(){
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + roll_number);
        System.out.println("Percentage: " + percentage);
        System.out.println("Grade: " + grade);
        System.out.println("isPass: " + isPass);
    }
}
