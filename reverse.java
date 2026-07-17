import java.util.Scanner;
class reverse{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int rev=0;
        int temp=n;
        while(temp!=0)
        {
            rev=(rev*10)+(temp%10);
            temp=temp/10;
        }
        if(rev==n)
        {
            System.out.println("palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }
    }
}