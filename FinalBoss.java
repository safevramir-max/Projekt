import java.util.Scanner;
import java.util.Random;



public class FinalBoss {
    public static void startFinalBoss(Scanner scanner, Random random) {
        System.out.println("--- ФИНАЛЬНЫЙ БОСС ---");

        for (int i = 1; i <= 3; i++) {
            int a = random.nextInt(150) + 1;
            int b = random.nextInt(150) + 1;
            boolean isPlus = random.nextBoolean();

            int result = isPlus ? (a + b) : (a - b);
            String op = isPlus ? " + " : " - ";

            System.out.print("Пример " + i + ": " + a + op + b + " = ");

            if (scanner.hasNextInt()) {
                int playerAnswer = scanner.nextInt();
                if (playerAnswer == result) {
                    System.out.println("Ты на шаг ближе к победе!");
                } else {
                    System.out.println("Мимо! Правильно: " + result);
                }
            } else {
                scanner.next();
            }
        }
        System.out.println("!!!Игра окончена, ты победил!!!");
    }
}