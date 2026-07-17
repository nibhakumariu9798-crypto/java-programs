import java.util.Scanner;
public class fact{
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int num=sc.nextInt();
        int fact=1;
        int sum=0;
        while(num>0)
        {
         int digit=num%10;
        for(int i=1;i<=num;i++)
        {
            fact=fact*i;
        }
           sum+=fact;
           num/=10; 
        }
        if(sum==num)
        {
            System.out.println("Given Number is Strong Number");
        }
        else
        {
            System.out.println("It is not Strong Number");
        }
       
    }
}