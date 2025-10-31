package version_vectorial;

public class Add extends BinaryOperator {
  public Add (Function left, Function right) {
    super(left, right);
  }

  @Override
  public DualNumber evaluate(double[] x) {
    DualNumber dn1 = left.evaluate(x);
    DualNumber dn2 = right.evaluate(x);
    double [] uprimeSum = new double[dn1.uprime.length];
    for (int i = 0; i < uprimeSum.length; i++) {
      uprimeSum[i] = dn1.uprime[i] + dn2.uprime[i];
    }

    return new DualNumber(dn1.u + dn2.u, uprimeSum);
  }
}
