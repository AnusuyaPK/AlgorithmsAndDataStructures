import java.util.Arrays;

class Item implements Comparable<Item> {
    int weight;
    int profit;
    double ratio;

    Item(int w, int p) {
        weight = w;
        profit = p;
        ratio = (double) p / w;
    }

    @Override
    public int compareTo(Item other) {
        // Sort in descending order of ratio
        if (this.ratio < other.ratio) return 1;
        else if (this.ratio > other.ratio) return -1;
        else return 0;
    }
}

public class FractionalKnapsack {
    public static void main(String[] args) {
        // Default input
        Item[] items = {
            new Item(10, 60),
            new Item(20, 100),
            new Item(30, 120)
        };
        int capacity = 50;

        // Sort items using Comparable
        Arrays.sort(items);

        double totalProfit = 0.0;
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

        System.out.println("Maximum Profit = " + totalProfit);
    }
}
