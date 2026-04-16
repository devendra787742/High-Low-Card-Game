import java.util.*;

public class HighLowGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int score = 0;
        int current = rand.nextInt(13) + 1;

        System.out.println("🎮 High-Low Card Game");

        while (true) {
            System.out.println("Current card: " + current);
            System.out.print("Will next be higher or lower? (h/l): ");
            char choice = sc.next().toLowerCase().charAt(0);

            int next = rand.nextInt(13) + 1;
            System.out.println("Next card: " + next);

            if ((choice == 'h' && next > current) ||
                (choice == 'l' && next < current)) {
                System.out.println("✅ Correct!");
                score++;
            } else if (next == current) {
                System.out.println("😐 Same number! No points.");
            } else {
                System.out.println("❌ Wrong!");
                break;
            }

            current = next;
            System.out.println("Score: " + score);
        }

        System.out.println("🎯 Final Score: " + score);
    }
}