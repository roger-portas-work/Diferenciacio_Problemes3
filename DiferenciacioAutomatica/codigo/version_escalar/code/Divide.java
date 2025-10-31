package version_escalar;

public class Divide extends BinaryOperator {
  public Divide (Function left, Function right) {
    super(left,right);
  }

  public DualNumber evaluate (DualNumber dn) {
    DualNumber dn1 = left.evaluate(dn);
    DualNumber dn2 = right.evaluate(dn);
    return new DualNumber(dn1.u / dn2.u, (dn1.uprime * dn2.u - dn1.u * dn2.uprime) / (dn2.u * dn2.u));
  }
}
