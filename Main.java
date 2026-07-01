import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the student name:");
        String name = sc.nextLine();
        int marks = sc.nextInt();
        if (marks >= 50)
        System.out.println(name + " is pass");
        else
        System.out.println(name + " is  fail");
        
    }
}