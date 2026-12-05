import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int streak = 0;
            boolean alert = false;

            for (int i = 0; i < n; i++) {
                int val = sc.nextInt();
                if (val == 0) {
                    streak++;
                    if (streak >= k) {
                        alert = true;
                    }
                } else {
                    streak = 0;
                }
            }

            System.out.println(alert ? "ALERT" : "SAFE");
        }
    }
}
