package version_escalar;

public class Cos implements Function {
  private Function func;

  public Cos (Function func) {
    this.func = func;
  }

  public DualNumber evaluate (DualNumber dn) {
    DualNumber dnEval = func.evaluate (dn);
    return new DualNumber(Math.cos(dnEval.u), -dnEval.uprime * Math.sin(dnEval.u));
  }
}
