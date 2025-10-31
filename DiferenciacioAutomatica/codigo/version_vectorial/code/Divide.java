package version_vectorial;

public class Divide extends BinaryOperator {
  public Divide (Function left, Function right) {
    super(left, right);
  }

  @Override
  public DualNumber evaluate(double[] x) {
    DualNumber dn1 = left.evaluate(x);
    DualNumber dn2 = right.evaluate(x);
    double[] uprimeDiv = new double[dn1.uprime.length];
    for(int i = 0; i < uprimeDiv.length; i++) {
      uprimeDiv[i] = (dn1.uprime[i] * dn2.u - dn1.u * dn2.uprime[i]) / (dn2.u * dn2.u);
    }

    return new DualNumber(dn1.u / dn2.u, uprimeDiv);
  }
}
