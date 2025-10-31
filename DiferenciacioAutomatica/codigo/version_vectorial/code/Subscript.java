package version_vectorial;

public class Subscript implements Function {
  private int index;
  public Subscript(int index) {
    this.index = index - 1;
  }

  public DualNumber evaluate(double[] x) {
    int ndimensions = x.length;
    double[] uprime = new double[ndimensions];
    for (int i = 0; i < ndimensions; i++) {
      uprime[i] = (i == index) ? 1.0 : 0.0;
    }
    return new DualNumber(x[index], uprime);
  }
}
