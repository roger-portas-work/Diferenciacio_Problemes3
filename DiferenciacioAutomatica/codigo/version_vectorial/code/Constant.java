package version_vectorial;

public class Constant implements Function {
  private double value;

  public Constant (double value) {
    this.value = value;
  }

  public DualNumber evaluate (double[] x) {
    return new DualNumber(this.value, new double[x.length]);
  }
}
