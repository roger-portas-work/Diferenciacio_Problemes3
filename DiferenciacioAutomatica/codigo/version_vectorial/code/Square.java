package version_vectorial;

public class Square implements Function {
  private Function func;

  public Square(Function func) {
    this.func = func;
  }

  public DualNumber evaluate(double[] x) {
    DualNumber dnEval = func.evaluate(x);
    double[] uprimeSquare = new double[dnEval.uprime.length];
    for (int i = 0; i < uprimeSquare.length; i++) {
      uprimeSquare[i] = 2 * dnEval.u * dnEval.uprime[i];
    }
    return new DualNumber(dnEval.u * dnEval.u, uprimeSquare);
  }
}
