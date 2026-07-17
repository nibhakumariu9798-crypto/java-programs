import java.util.Scanner;
public class divisible{
public static void main(String[] args) {
    Scanner Sc= new Scanner (System.in);
    int number=Sc.nextInt();
    if(number%5==0)
    {
        System.out.println("Number is divisible by 5");
    }
    else{
        System.out.println("Number is not divisible by 5");
    }
}
}