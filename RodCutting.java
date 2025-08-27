package assignment2;

import java.util.LinkedList;

public class RodCutting {
    private final int[] prices;

    public RodCutting(int[] prices)
    {
        this.prices = prices;
    }

    public LinkedList<Integer> best_cuts()
    {
        // TODO: Task 2
        LinkedList<Integer> finalCuts = new LinkedList<>(); // To store the final cuts we need
        int [] r = new int[prices.length+1];                // Stores the optimal revenue for each length up to n, incrementally
        int [] optimalCuts = new int[prices.length+1];      // Stores optimal cut for each length
        r[0] = 0;                                           // The price for a rod of length 0 is 0

        for (int j=1; j<=prices.length; j++) {              // Calculate optimal revenue for each length from 1 to n
            int bestRevenue = Integer.MIN_VALUE;            // Initialise bestRevenue as a tiny number so it will be overwritten immediately

            for (int i=1; i<=j; i++) {                      // For every previous solution up to j
                int currentRevenue = prices[i-1] + r[j-i];  // Calculate the revenue for the current cut
                if (currentRevenue > bestRevenue) {         // Save the best revenue so far
                    bestRevenue = currentRevenue;
                    optimalCuts[j] = i;                     // store the cut made to generate that revenue
                }
            }
            r[j] = bestRevenue;                             // Store the best revenue for this length
        }

        int l = prices.length;                               // Start at the total rod length
        while (l>0) {                                        // Until the rod is depleted
            finalCuts.add(optimalCuts[l]);                   // Add the optimal cut at l to finalCuts
            l -= optimalCuts[l];                             // subtract that cut from the rod length
        }
        return finalCuts;                                   // return the best cuts
    }

    public static void main(String[] args) {
        int[] prices = {  1, 5, 8, 9, 12, 14, 17, 19, 20, 21 };
        LinkedList<Integer> cuts = new RodCutting(prices).best_cuts();
        System.out.println("The best cuts for a rod of length " + prices.length + "m are");
        int total_price=0;
        for (Integer cut : cuts)
        {
            System.out.println(" - " + cut + "m selling at €"+prices[cut-1]);
            total_price += prices[cut-1];
        }
        System.out.println("The overall price is €"+total_price+".");
    }
}