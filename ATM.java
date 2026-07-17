import java.util.Scanner;
public class ATM{
    public static void main(String [] args){
        int amount=5000;
        Scanner Sc=new Scanner(System.in);
        int withdraw = Sc.nextInt();
        System.out.println("Withdraw:"+withdraw);
        if (withdraw>amount)
        {
            System.out.println("Insufficient Money");
        }
        else{
            System.out.println("Sufficient");
        }
    }
}