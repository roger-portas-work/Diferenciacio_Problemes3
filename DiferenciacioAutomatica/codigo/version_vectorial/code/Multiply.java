package version_vectorial;

public class Multiply extends BinaryOperator {
  public Multiply (Function func1, Function func2) {
    super(func1,func2);
  }

  public DualNumber evaluate(double[] x) {
    DualNumber dn1 = left.evaluate(x);
    DualNumber dn2 = right.evaluate(x);
    double[] uprimeProduct = new double[dn1.uprime.length];
    for (int i = 0; i < uprimeProduct.length; i++) {
      uprimeProduct[i] = dn1.uprime[i] * dn2.u + dn1.u * dn2.uprime[i];
    }

    return new DualNumber(dn1.u * dn2.u, uprimeProduct);
  }
}
