import java.util.Scanner;
public class Percentage{
    public static void main(String args[]){
        int maxScore=500;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your score:");
        int userScore = sc.nextInt();
        double percentage = ((double)userScore/maxScore)*100;
        System.out.println("Your percentage:"+percentage+"%");
        sc.close();
    }
}