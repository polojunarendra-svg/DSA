import java.util.Scanner;
class CellsWithOddVal {
    public int oddCells(int n, int m, int[][] indices) {
        int[] rowCounts = new int[n];
        int[] colCounts = new int[m];
        for (int i = 0; i < indices.length; i++) {
            int rowIdx = indices[i][0];
            int colIdx = indices[i][1];
            rowCounts[rowIdx]++;
            colCounts[colIdx]++;
        }
        int oddCount = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                int cellValue = rowCounts[i] + colCounts[j];
                if (cellValue % 2 != 0) {
                    oddCount++;
                }
            }
        }
        return oddCount;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n rowls and m columns : ");
        int n = sc.nextInt();
        int m = sc.nextInt();
        System.out.print("Enter number of operations: ");
        int ops = sc.nextInt();
        int[][] indices = new int[ops][2];
        System.out.println("Enter row and col for each operation:");
        for (int i = 0; i < ops; i++) {
            indices[i][0] = sc.nextInt();
            indices[i][1] = sc.nextInt();
        }

        CellsWithOddVal sl = new CellsWithOddVal();
        System.out.println("Number of odd cells: " + sl.oddCells(n, m, indices));
    }
}