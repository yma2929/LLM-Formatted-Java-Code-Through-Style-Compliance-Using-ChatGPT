public class ArrayStats {
  private int[] data;

  public ArrayStats(int[] data) {
    this.data = data;
  }

  public int sum() {
    int s = 0;
    for (int i = 0; i < data.length; i++) {
      s += data[i];
    }
    return s;
  }

  public double mean() {
    return (double) sum() / data.length;
  }

  public int max() {
    int m = data[0];
    for (int i = 1; i < data.length; i++) {
      if (data[i] > m) {
        m = data[i];
      }
    }
    return m;
  }
}
