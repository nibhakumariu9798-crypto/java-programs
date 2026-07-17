import java.util.Scanner;
public class attendance{
    public static void main(String [] args){
        
        int present=0;
        int absent=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("How many students are present in the class?");
        int size=sc.nextInt();
        sc.nextLine();
        String choice[] = new String[size];
        for(int j=0;j<=size-1;j++)
        {
            choice[j]=sc.nextLine();
    
        }
        /*int total=30;
        int present=0;
        int absent=0;*/
        
            
                for(int k=0;k<=size-1;k++ )
                {
                    if(choice[k].equals("YES"))
                    {
                        present+=1;

                    }
                    else{
                        absent+=1; 
                    }
                }
    
        
        System.out.println("Total number of students present is:"+present);
        System.out.println("Total number of students absent is:"+absent);
    }
}