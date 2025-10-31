package version_escalar;

public class Sin implements Function {
  private Function func;
  public Sin(Function func) {
    this.func = func;
  }

  public DualNumber evaluate (DualNumber dn) {
    DualNumber dnEval = func.evaluate(dn);
    return new DualNumber(Math.sin(dnEval.u), dnEval.uprime * Math.cos(dnEval.u));
  }
}
