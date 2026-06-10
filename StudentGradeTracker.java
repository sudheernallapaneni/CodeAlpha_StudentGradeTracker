import java.util.Scanner;
public class StudentGradeTracker{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();
        String[] names = new String[n];
        int[] grade = new int[n];
        int highest;
        int lowest;
        String higheststudent;
        String loweststudent;
        int total = 0;
        for(int i=0; i<n; i++){
            System.out.println("\nStudent "+(i+1));
            System.out.println("Enter student name: ");
            names[i] = sc.nextLine();
            System.out.println("Enter Grade: ");
            grade[i] = sc.nextInt();
            sc.nextLine();
            total += grade[i];
        }
        highest = grade[0];
        lowest = grade[0];
        higheststudent = names[0];
        loweststudent = names[0];
        double average = (double)total/n;
        for(int i=0; i<n; i++){
            if(grade[i]>highest){
                highest = grade[i];
                higheststudent = names[i];
            }
            if(grade[i]<lowest){
                lowest = grade[i];
                loweststudent = names[i];
            }
        }
        System.out.println("--------Student Grade Report--------");
        for(int i=0; i<n; i++){
            System.out.println(names[i]+" = "+grade[i]);
        }
        System.out.println("Average Score = "+average);
        System.out.println("Highest Score = "+highest+"( "+higheststudent+")");
        System.out.println("Lowest Score = "+lowest+"( "+loweststudent+")");
        sc.close();
    }
}