import java.util.Scanner;
public class Flower
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the how many data:");
        int size=sc.nextInt();
        System.out.println("Enter the data:");
         
        String [] str=new String[size];
        for(int i=0;i<size;i++)
        {
            System.out.println("Enter the data:"+i);
             str[i]=sc.next();
        }
        for(String var:str)
        {
            System.out.println(var);
        }
        char[] ch=new char[size];
        char c =char(str);
    }
}