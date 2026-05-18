import java.util.Scanner;
import java.util.Locale;

public class BMICalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);
        showLoadingScreen();
        System.out.print("  What is your name? ");
        String name = scanner.nextLine();
        System.out.print("  How old are you? ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.println("  What is your gender?");
        System.out.println("  1. Male");
        System.out.println("  2. Female");
        System.out.println("  3. Prefer not to say");
        int gender = scanner.nextInt();
        scanner.nextLine();
        char repeat;
        do {
            int unitChoice = getUnitChoice(scanner);
            double weight = (unitChoice == 1)
                ? getValidInput(scanner, "  Enter your weight in kilograms:", 10, 600)
                : getValidInput(scanner, "  Enter your weight in pounds:", 22, 1300);
            double height = (unitChoice == 1)
                ? getValidInput(scanner, "  Enter your height in centimeters:", 50, 250)
                : getValidInput(scanner, "  Enter your height in inches:", 20, 100);
            double bmi = calculator(unitChoice, weight, height);
            printBMIResult(bmi, name, age, gender, scanner);
            repeat = askToRepeat(scanner);
        } while (repeat == 'Y' || repeat == 'y');
        System.out.println();
        System.out.println("  It will all work out if you WORK OUT, " + name + "!");
    }

    public static void showLoadingScreen() {
        System.out.println("  ================================");
        System.out.println("      B M I  C A L C U L A T O R");
        System.out.println("  ================================");
        System.out.println("\n  Loading");
        try {
            for (int i = 0; i < 10; i++) {
                Thread.sleep(1000);
                System.out.print(".");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("\n  Let's check your BMI!\n");
    }

    public static int getUnitChoice(Scanner scanner) {
        int choice;
        while (true) {
            System.out.println("  How are we measuring today?");
            System.out.println("  1. Metric  (kg / cm)");
            System.out.println("  2. Imperial (lbs / inches)");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                if (choice == 1 || choice == 2) {
                    break;
                } else {
                    System.out.println("  Just 1 or 2, nothing else.");
                }
            } else {
                System.out.println("  That doesn't look right, try again.");
                scanner.next();
            }
        }
        return choice;
    }

    public static double getValidInput(Scanner scanner, String prompt, double min, double max) {
        double value;
        while (true) {
            System.out.println(prompt);
            if (scanner.hasNextDouble()) {
                value = scanner.nextDouble();
                if (value >= min && value <= max) {
                    break;
                } else {
                    System.out.printf("  Keep it between %.1f and %.1f.%n", min, max);
                }
            } else {
                System.out.println("  That doesn't look right, enter a number.");
                scanner.next();
            }
        }
        return value;
    }

    public static double calculator(int unitChoice, double weight, double height) {
        if (unitChoice == 1) {
            double heightInMeters = height / 100.0;
            return weight / (heightInMeters * heightInMeters);
        } else {
            return (703 * weight) / (height * height);
        }
    }

    public static void printBMIResult(double bmi, String name, int age, int gender, Scanner scanner) {
        System.out.println();
        System.out.printf("  Hey " + name + ", your BMI is: %.2f%n", bmi);
        System.out.println();

        if (bmi < 18.5) {
            System.out.println("  Category: Underweight");
            System.out.println();
            System.out.println("  Goal: Calorie Surplus - eat more than you burn.");
            System.out.println();
            System.out.println("  Food to focus on:");
            System.out.println("  - Eggs, peanut butter, avocado, nuts          (fats & protein)");
            System.out.println("  - Brown rice, oats, whole wheat bread          (carbs)");
            System.out.println("  - Full fat dairy, protein shakes               (extra protein & calories)");
            System.out.println();
            System.out.println("  Exercise:");
            System.out.println("  - Focus on building muscle");
            System.out.println("  - Avoid too much cardio");
            System.out.println("  - Lift 3 days a week, take it slowly though");
            System.out.println();
            System.out.println("  " + name + ", consistency builds muscle and it's okay to have an off day.");

        } else if (bmi < 25.0) {
            System.out.println("  Category: Normal weight");
            System.out.println();
            System.out.println("  Goal: Body Recomposition - build muscle, stay lean.");
            System.out.println();
            System.out.println("  Food to focus on:");
            System.out.println("  - Chicken, fish, eggs                          (protein)");
            System.out.println("  - Sweet potato, oats, brown rice               (carbs)");
            System.out.println("  - Eat vegetables and drink water regularly");
            System.out.println();
            System.out.println("  Exercise:");
            System.out.println("  - Strength training 3 to 4 times a week");
            System.out.println("  - Cardio at least twice a week");
            System.out.println("  - Focus on consistency over intensity");
            System.out.println();
            System.out.println("  " + name + ", you're in a good place, keep it up.");

        } else if (bmi < 30.0) {
            System.out.println("  Category: Overweight");
            System.out.println();
            System.out.println("  Goal: Calorie Deficit - eat less, move more.");
            System.out.println();
            System.out.println("  Food to avoid:");
            System.out.println("  - Processed sugar, fizzy drinks, fast food     (cut these)");
            System.out.println("  - Large portions, late night eating             (watch these)");
            System.out.println();
            System.out.println("  Food to focus on:");
            System.out.println("  - Lean protein, vegetables, whole foods        (prioritise these)");
            System.out.println("  - Drink more water                             (seriously helps)");
            System.out.println();
            System.out.println("  Exercise:");
            System.out.println("  - Walk at least 15 minutes a day");
            System.out.println("  - Start slow and build your way up");
            System.out.println();
            System.out.println("  " + name + ", good habits build a good body.");

        } else {
            System.out.println("  Category: Obese");
            System.out.println();
            System.out.println("  Goal: Calorie Deficit - reduce intake and move more.");
            System.out.println();
            System.out.println("  Food to avoid:");
            System.out.println("  - Processed sugar, fizzy drinks, fast food     (cut these)");
            System.out.println("  - Large portions, late night eating             (watch these)");
            System.out.println();
            System.out.println("  Food to focus on:");
            System.out.println("  - Lean protein, vegetables, whole foods        (prioritise these)");
            System.out.println("  - Drink more water                             (seriously helps)");
            System.out.println();
            System.out.println("  Exercise:");
            System.out.println("  - Walk at least 15 minutes a day");
            System.out.println("  - Start slow and build your way up");
            System.out.println();
            System.out.println("  " + name + ", good habits build a good body.");
        }

        System.out.println();
        System.out.println("  Now tell us your fitness goal:");
        System.out.println("  1. Lose weight");
        System.out.println("  2. Build muscle");
        System.out.println("  3. Maintain and tone");
        System.out.println("  4. Just curious about my BMI");
        int goal = scanner.nextInt();
        scanner.nextLine();
        System.out.println();

        if (goal == 1) {
            System.out.println("  Lose weight: stay in a calorie deficit, track what you eat and move daily.");
            System.out.println("  Small steps every day add up.");
        } else if (goal == 2) {
            System.out.println("  Build muscle: eat enough protein, lift consistently,");
            System.out.println("  sleep well and give your body time to grow.");
        } else if (goal == 3) {
            System.out.println("  Maintain and tone: keep your diet balanced,");
            System.out.println("  mix cardio and strength, stay consistent.");
        } else {
            System.out.println("  That's cool, " + name + ". Now you know where you stand.");
            System.out.println("  Knowledge is the first step to anything.");
        }
        System.out.println();
    }

    public static char askToRepeat(Scanner scanner) {
        System.out.print("  Want to run it again? (Y/N): ");
        String input = scanner.next();
        scanner.nextLine();
        return input.charAt(0);
    }
}