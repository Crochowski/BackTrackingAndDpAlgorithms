package assignment2;

import java.util.Arrays;

public class HDDAllocation {
    private final int[] hdds;
    private final int[] files;
    private final int[] allocations;
    private final int[] capacities;


    public HDDAllocation(int[] hdds, int[] files)
    {
        this.hdds = hdds;
        this.files = files;
        this.allocations = new int[files.length];
        this.capacities = Arrays.copyOf(hdds, hdds.length);
    }

    /**
     * This method is used to provide a default parameter of 0 the first time we call generate_allocation.
     */
    public int[] generate_allocation() {
        return generate_allocation(0);
    }

    public int[] generate_allocation(int n) {
        // TODO: Task 1
        if (n == files.length) {                                        // If we have placed all files
            return this.allocations;                                    // return the solution
        }

        for (int i=0; i<hdds.length; i++) {                             // Otherwise, try to place the current file on a drive
            if (capacities[i] >= files[n]) {                            // If the file fits
                allocations[n] = i;                                     // Place it
                capacities[i] -= files[n];                              // Deduct the file size from hdd capacity
                int[] result = generate_allocation(n + 1);           // Move to next file and capture result

                if (result != null) {                                   // If the result is not null
                    return result;                                      // return it
                }
                else {                                                  // Otherwise, restore capacity and backtrack
                    capacities[i] += files[n];
                }
            }
        }
        return null;                                                    // return null if no valid allocation found
    }

    public static void main(String[] args) {
        int[] hdds = {1000, 1000, 2000};
        int[] files = {300, 200, 300, 1200, 400, 700, 700 };

        int[] allocation = new HDDAllocation(hdds, files).generate_allocation();
        for (int i=0; i<allocation.length; i++) {
            System.out.println("File "+i+" has size " + files[i] + "MB and goes on HDD"+allocation[i] + ".");
        }
        for (int j=0; j<hdds.length; j++)
        {
            int space_used = 0;
            for (int i=0; i<allocation.length; i++) {
                if (allocation[i]==j) {
                    space_used += files[i];
                }
            }
            System.out.println("HDD"+ j + " space used " + space_used + "MB / " + hdds[j] + "MB.");
        }
    }
}
