import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int G = sc.nextInt();
        int R = sc.nextInt();
        int T = sc.nextInt();
        
        int cycleTime = T % (G + R);
        
        if (cycleTime < G) {
            System.out.println("GREEN");
        } else {
            System.out.println("RED");
        }
        
        sc.close();
    }
}
