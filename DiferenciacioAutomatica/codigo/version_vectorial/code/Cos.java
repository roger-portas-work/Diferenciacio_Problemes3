package version_vectorial;

public class Cos implements Function {
  private Function func;
  public Cos(Function func) {
    this.func = func;
  }

  @Override
  public DualNumber evaluate(double[] x) {
    DualNumber dnEval = func.evaluate(x);
    double[] uprimeCos = new double[dnEval.uprime.length];
    for (int i = 0; i < uprimeCos.length; i++) {
      uprimeCos[i] = -dnEval.uprime[i] * Math.sin(dnEval.u);
    }
    return new DualNumber(Math.cos(dnEval.u), uprimeCos);
  }
}
