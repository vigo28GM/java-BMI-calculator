import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

    final int MIN_HEIGHT_CM = 50;   // 0.5 m
    final int MAX_HEIGHT_CM = 250;  // 2.5 m
    final int MIN_WEIGHT_KG = 10;   // very light
    final int MAX_WEIGHT_KG = 300;  

        Scanner scanner = new Scanner(System.in);
        Calculation calculation = new Calculation();
        System.out.println("|===> ĶMI kalkulātors <===|");

        // ----- Height ---------------------------------------------------------
        while (true) {
            System.out.print("Ievadiet augumu centimetros: ");
            if (scanner.hasNextInt()) {
              double heightCm = Double.parseDouble(scanner.nextLine());
                if (heightCm >= MIN_HEIGHT_CM && heightCm <= MAX_HEIGHT_CM) {
                    calculation.getHeigtM(heightCm);
                    break;
                } else {
                    System.out.printf(
                        "Augumam jābūt starp %d cm un %d cm.%n",
                        MIN_HEIGHT_CM, MAX_HEIGHT_CM);
                }
            } else {
                System.out.println("Ievadiet veselu skaitli.");
                scanner.next();               // discard invalid token
            }
        }

        // ----- Weight ---------------------------------------------------------
        while (true) {
            System.out.print("Ievadiet masu kilogramos: ");
            if (scanner.hasNextInt()) {
               double weightKg = Double.parseDouble(scanner.nextLine());
                if (weightKg >= MIN_WEIGHT_KG && weightKg <= MAX_WEIGHT_KG) {
                    calculation.getbmiRaw(weightKg);
                    break;
                } else {
                    System.out.printf(
                        "Masai jābūt starp %d kg un %d kg.%n",
                        MIN_WEIGHT_KG, MAX_WEIGHT_KG);
                }
            } else {
                System.out.println("Ievadiet veselu skaitli.");
                scanner.next();               // discard invalid token
            }
        }

        // ----- Calculation ----------------------------------------------------
    //    double heightM = heightCm / 100.0;                     // convert cm → m
     //   double bmiRaw = weightKg / (heightM heightM);       // BMI formula
     //   double bmiRounded = Math.round(bmiRaw 100.0) / 100.0; // two‑decimal rounding

        // ----- Category -------------------------------------------------------
        String category;
        if (calculation.showbmiRounded() < 18.5) {
            category = "Nepietiekama ķermeņa masa";
        } else if (calculation.showbmiRounded() < 25) {
            category = "Normāla ķermeņa masa";
        } else if (calculation.showbmiRounded() < 30) {
            category = "Lieka ķermeņa masa";
        } else {
            category = "Aptaukošanās";
        }

        // ----- Output ---------------------------------------------------------
        System.out.println("\nJūsu ĶMI: " + calculation.showbmiRounded());
        System.out.println("Kategorija: " + category);

        scanner.close();
    }
}