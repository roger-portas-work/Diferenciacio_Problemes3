package version_vectorial;

public class Sub extends BinaryOperator {
  public Sub(Function left, Function right) {
    super(left, right);
  }

  public DualNumber evaluate(double[] x) {
    DualNumber dn1 = left.evaluate(x);
    DualNumber dn2 = right.evaluate(x);
    double[] uprimeSub = new double[dn1.uprime.length];
    for (int i = 0; i < uprimeSub.length; i++) {
      uprimeSub[i] = dn1.uprime[i] - dn2.uprime[i];
    }

    return new DualNumber(dn1.u - dn2.u, uprimeSub);
  }
}
