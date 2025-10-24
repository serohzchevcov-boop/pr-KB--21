import java.util.Random;
import java.util.Scanner;

public class Task2_Variant4 {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner sc = new Scanner(System.in);
        int number = random.nextInt(100) + 1;
        int guess;
        int attempts = 0;
        do {
            System.out.print("Введіть число: ");
            guess = sc.nextInt();
            attempts++;
            if (guess > number) System.out.println("Менше");
            else if (guess < number) System.out.println("Більше");
        } while (guess != number);
        System.out.println("Ви вгадали за " + attempts + " спроб!");
    }
}