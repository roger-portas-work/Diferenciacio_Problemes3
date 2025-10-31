package version_vectorial;

public class Sin implements Function {
  private Function func;
  public Sin(Function func) {
    this.func = func;
  }

  public DualNumber evaluate(double[] x) {
    DualNumber dnEval = func.evaluate(x);
    double[] uprimeSin = new double[dnEval.uprime.length];
    for (int i = 0; i < uprimeSin.length; i++) {
      uprimeSin[i] = dnEval.uprime[i] * Math.cos(dnEval.u);
    }

    return new DualNumber(Math.sin(dnEval.u), uprimeSin);
  }
}
