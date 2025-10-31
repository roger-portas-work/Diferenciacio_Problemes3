package version_escalar;

public class Square implements Function {
  private Function func;
  public Square (Function func) {
    this.func = func;
  }

  public DualNumber evaluate (DualNumber dn) {
    DualNumber dnEval = func.evaluate(dn);
    return new DualNumber(dnEval.u * dnEval.u, 2 * dnEval.u *dnEval.uprime);
  }
}
