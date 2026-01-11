import java.util.*;

class Item {
    int weight, profit;
    double ratio;
    Item(int w, int p) {
        weight = w;
        profit = p;
        ratio = (double)p / w;
    }
}

public class KnapsackComparison {
    
    // Fractional Knapsack (Greedy)
    static double fractionalKnapsack(Item[] items, int capacity) {
        Arrays.sort(items, (a, b) -> Double.compare(b.ratio, a.ratio));
        double totalProfit = 0;
        int remaining = capacity;

        for (Item item : items) {
            if (item.weight <= remaining) {
                totalProfit += item.profit;
                remaining -= item.weight;
            } else {
                totalProfit += item.ratio * remaining;
                break;
            }
        }
        return totalProfit;
    }

    // 0/1 Knapsack (Dynamic Programming)
    static int zeroOneKnapsack(Item[] items, int capacity) {
        int n = items.length;
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= capacity; w++) {
                if (items[i - 1].weight <= w)
                    dp[i][w] = Math.max(items[i - 1].profit + dp[i - 1][w - items[i - 1].weight], dp[i - 1][w]);
                else
                    dp[i][w] = dp[i - 1][w];
            }
        }
        return dp[n][capacity];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        Item[] items = new Item[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter profit and weight of item " + (i + 1) + ": ");
            int p = sc.nextInt();
            int w = sc.nextInt();
            items[i] = new Item(w, p);
        }

        System.out.print("Enter capacity of knapsack: ");
        int capacity = sc.nextInt();

        double fracProfit = fractionalKnapsack(items, capacity);
        int zeroOneProfit = zeroOneKnapsack(items, capacity);

        System.out.println("\nFractional Knapsack Profit = " + fracProfit);
        System.out.println("0/1 Knapsack Profit = " + zeroOneProfit);

        sc.close();
    }
}
