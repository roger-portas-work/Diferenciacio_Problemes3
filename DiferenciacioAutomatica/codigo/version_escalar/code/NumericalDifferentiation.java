package version_escalar;

public class NumericalDifferentiation {
  public static double finiteDifference (Function func, double x ,double epsilon) {
    DualNumber fd1 = func.evaluate(new DualNumber(x + epsilon, 0));
    DualNumber fd2 = func.evaluate(new DualNumber(x,0));
    return (fd1.u - fd2.u) / epsilon;
  }
}
