import java.util.Scanner;

public class Codsoft2 {
    public static void main(String[] args) {
        System.out.println("==================================Student Grade Calculator==================================");

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total number of subjects : ");
        int tot = sc.nextInt();
        int totMarks = 0;
        int[] marks = new int[tot];
        for(int i = 0; i < tot; i++) {

            System.out.print("Enter Mark " + (i + 1) + ": ");

            marks[i] = sc.nextInt();

            if(marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks! Enter marks between 0 and 100.");
                return;
            }

            totMarks += marks[i];
        }
        double perc = ((double)totMarks/(tot*100))*100;
        System.out.println("Total Marks: "+totMarks);
        System.out.printf("Percentage Marks: %.2f%%\n", perc);
        if(perc<=100 && perc>=91) System.out.print("Grade:O");
        else if(perc>=81) System.out.print("Grade:A");
        else if(perc>=71) System.out.print("Grade:B");
        else if(perc>=61) System.out.print("Grade:C");
        else if(perc>=51) System.out.print("Grade:D");
        else if(perc>=40) System.out.print("Grade:E");
        else if(perc>=0) System.out.print("Fail.");
        else System.out.print("You might have entered any mark wrongly.");
    }
}