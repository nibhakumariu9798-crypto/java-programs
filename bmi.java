import java.util.Scanner;

public class bmi {
    public static void main(String[] args) {
        // Reading weight and height as float values
        try (Scanner scanner = new Scanner(System.in)) {
            // Reading weight and height as float values
            if (scanner.hasNextFloat()) {
                float weight = scanner.nextFloat();
                float heightCm = scanner.nextFloat();
                
                // Convert height from centimeters to meters
                float heightM = heightCm / 100.0f;
                
                // Calculate BMI
                float bmi = weight / (heightM * heightM);
                
                // Determine health classification and display corresponding message
                if (bmi < 18.5f) {
                    System.out.println("You are underweight. Have an apple daily.");
                } else if (bmi >= 18.5f && bmi < 25.0f) {
                    // Matching the exact string from the public test case output
                    System.out.println("You are normal. Go walking daily and maintain it.");
                } else if (bmi >= 25.0f && bmi < 30.0f) {
                    System.out.println("You are overweight. Go to the gym daily.");
                } else {
                    System.out.println("You are obese. You need to see a doctor.");
                }
            }
        }
    }
}