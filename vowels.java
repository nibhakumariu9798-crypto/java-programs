import java.util.Scanner;
class vowels{
    public static void main(String [] args){
        Scanner Sc=new Scanner(System.in);
        System.out.print("Enter a string :");
        String str=Sc.nextLine();
        switch (str) {
            case "a":
            case "A":
            case "e":
            case "E":
            case "i":
            case "I":
            case "o":
            case "O":
            case "u":
            case "U":
                System.out.println("The letter is a vowel.");
                break;
            default:
                System.out.println("The letter is not a vowel.");
        }
    }
}