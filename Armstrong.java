import java.util.Scanner;
public class Armstrong {
    public static void main(String args[]){
        Scanner sc= new Scanner (System.in);
        int num=sc.nextInt();
        int temp=num;
        int sum=0;
        while(num!=0)
        {
            int r =num%10;
            sum=r*r*r+sum;
            num=num/10;
        }
        if(temp==sum)
        {
            System.out.println("Given Number is Armstrong Number"+sum);
        }
        else
        {
            System.out.println("It is not Armstrong");
        }
    }
    }