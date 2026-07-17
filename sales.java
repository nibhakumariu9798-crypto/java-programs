import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] sales = new int[7];
        int totalSales = 0;
        int highestSales;

        System.out.println("Enter sales for 7 days:");

        for (int i = 0; i < 7; i++) {
            System.out.print("Day " + (i + 1) + ": ");
            sales[i] = sc.nextInt();
            totalSales += sales[i];
        }

        highestSales = sales[0];
        for (int i = 0; i < 7; i++) {
            if (sales[i] > highestSales) {
                highestSales = sales[i];
            }
        }
        System.out.println("Total Sales = " + totalSales);
        System.out.println("Highest Sales = " + highestSales);
    }
}