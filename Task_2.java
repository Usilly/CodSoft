import java.util.*;

public class Task_2 {
    public static void main(String[] args) {
        System.out.println("STUDENT MARKS CALCULATOR~`");
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of subject:");
        int number_of_subject=sc.nextInt();
        System.out.println();
        int sum=0;
        for(int i=0;i<number_of_subject;i++){

            System.out.print("Enter marks in subject"+(i+1)+":");
            int mark=sc.nextInt();
            sum=sum+mark;

        }
        System.out.println();
        System.out.println("Total marks is:"+sum);

        double per=((double) sum/number_of_subject);
        System.out.printf("Your PERCENTAGE is:%.2f%%\n",per);
        if(per>90){
            System.out.println("Your Grade is :A+");
        }
        else if(per>80){
            System.out.println("Your Grade is :A");
        }
        else if(per>70){
            System.out.println("Your Grade is :B+");
        }
        else if(per>60){
            System.out.println("Your Grade is :B");
        }
        else if(per>50){
            System.out.println("Your Grade is :C");
        }
        else if(per>40){
            System.out.println("Your Grade is :D");
        }
        else if(per>=33){
            System.out.println("Your Grade is :pass with grace");
        }
        else{
            System.out.println("Your grade is :fail");
        }

    }

}