import java.util.Scanner;
public class SAMPLEATTENDANCE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of students:");
        int size = sc.nextInt();
        sc.nextLine(); // Consume the newline character
        String[] choice = new String[size];
        
        for (int j = 0; j < size; j++) {
            System.out.println("Is student " + (j + 1) + " present? (YES/NO)");
            choice[j] = sc.nextLine();
        }
        
        int present = 0;
        int absent = 0;
        
        for (int k = 0; k < size; k++) {
            if (choice[k].equalsIgnoreCase("YES")) {
                present++;
            } else {
                absent++;
            }
        }
        
        System.out.println("Total number of students present: " + present);
        System.out.println("Total number of students absent: " + absent);
    }
}