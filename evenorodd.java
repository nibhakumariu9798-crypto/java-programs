import java.util.Scanner;
class even{
    public static void main(String[] args){
    Scanner Sc= new Scanner(System.in);
    int number= Sc.nextInt();
    if(number%2==0)
    {
        System.out.println("It is an even");
    }
    else{
        System.out.println("It is odd");
    }
    }
}