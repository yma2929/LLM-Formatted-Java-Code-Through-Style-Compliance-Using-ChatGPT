public class MatrixOps {
  public static int[][] multiply(int[][] a, int[][] b) {
    int n = a.length, m = b[0].length, k = a[0].length;
    int[][] c = new int[n][m];

    for (int i = 0; i < n; i++) {
      for (int j = 0; j < m; j++) {
        for (int x = 0; x < k; x++) {
          c[i][j] += a[i][x] * b[x][j];
        }
      }
    }
    return c;
  }

  public static void print(int[][] m) {
    for (int[] row : m) {
      for (int v : row) {
        System.out.print(v + " ");
      }
      System.out.println();
    }
  }
}