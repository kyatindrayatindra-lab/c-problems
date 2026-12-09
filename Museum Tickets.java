import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNextInt()) {
            int T = sc.nextInt();
            
            while (T-- > 0) {
                int N = sc.nextInt();
                int minPrice = Integer.MAX_VALUE;
                int totalCost = 0;
                
                for (int i = 0; i < N; i++) {
                    int price = sc.nextInt();
                    if (price < minPrice) {
                        minPrice = price;
                    }
                    totalCost += minPrice;
                }
                
                System.out.println(totalCost);
            }
        }
        
        sc.close();
    }
}
