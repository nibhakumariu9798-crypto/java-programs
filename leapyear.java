import java.util.Scanner;
public class leapyear{
    public static void main(String []args){
        Scanner Sc= new Scanner(System.in);
        int year=Sc.nextInt();
        if(year%100!=0 && year%4==0 || year%400==0)
        {
            System.out.println("It is a Leap year");
        }
        else{
            System.out.println("It is not a Leap year");
        }
    }
    }