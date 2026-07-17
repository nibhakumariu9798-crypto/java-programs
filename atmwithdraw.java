import java.util.Scanner;
public class atmwithdraw{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int totalwithdrawal=0;
        int highestwithdrawal;
        System.out.println("Enter the array size:");    
        int size=sc.nextInt();
        int [] amount=new int[size];
        for(int i=0;i<size;i++)
        {
            System.out.println("Enter the amount"+(i+1)+":");
            amount[i]=sc.nextInt();
            totalwithdrawal+=amount[i];
        }
        highestwithdrawal=amount[0];
        for(int i=0;i<size;i++)
        {
            if(amount[i]>highestwithdrawal)
            {
                highestwithdrawal=amount[i];
            }
        }
        System.out.println("Total withdrawal: "+totalwithdrawal);
        System.out.println("Highest withdrawal: "+highestwithdrawal);

    }
}