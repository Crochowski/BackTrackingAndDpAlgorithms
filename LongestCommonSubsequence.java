package assignment2;

public class LongestCommonSubsequence {
    private final String X;
    private final String Y;
    private final int[][] grid;

    public LongestCommonSubsequence(String X, String Y)
    {
        this.X = X;
        this.Y = Y;
        this.grid = new int[X.length()+1][Y.length()+1];
    }

    public String compare() {
        // TODO: Task 3
        // First, build the matrix
        for (int i=1; i<X.length()+1; i++) {                    // Iterate over rows
            for (int j=1; j<=Y.length(); j++) {                 // Iterate over columns
                if (X.charAt(i-1) == Y.charAt(j-1)) {           // If the characters match
                    grid[i][j] = grid[i-1][j-1] + 1;            // Place diagonal + 1 @ grid[i][j]
                }
                else {                                          // Otherwise, place the greater of the top or left of grid[i][j]
                    grid[i][j] = Math.max(grid[i-1][j], grid[i][j-1]);
                }
            }
        }

        // Now reconstruct the LCS
        char[] lcsArray = new char[grid[X.length()][Y.length()]];        // The length of lcsArray is found in bottom right of grid
        int Xindex = X.length();                                         // Start looking at chars from the bottom right of grid
        int Yindex = Y.length();

        int count = grid[X.length()][Y.length()];                       // Store the length of the string to reconstruct
        while (count > 0) {                                             // Until the string is fully reconstructed
            char charX = X.charAt(Xindex-1);                            // Get the current char to compare for each string
            char charY = Y.charAt(Yindex-1);

            if (charX == charY) {                                       // If the chars match
                lcsArray[count-1] = charX;                              // Add it
                count--;                                                // decrement the remaining chars to reconstruct
                Yindex--;                                               // Move up diagonally
                Xindex--;
            }

            else {                                                          // If the chars don't match
                if (grid[Xindex-1][Yindex] >= grid[Xindex][Yindex-1]) {
                    Xindex--;                                               // Move up the grid if num there >= num to left
                }
                else {
                    Yindex--;                                               // Move left otherwise
                }
            }
        }
        return new String(lcsArray);
    }

    public static void main(String[] args) {
        String X = "ABCBDAB";
        String Y = "BDCABA";
        String Z = new LongestCommonSubsequence(X,Y).compare();
        System.out.println("The longest common subsequence of '" +X + "' and '" + Y + "' is '" + Z + "'.");
    }
}
