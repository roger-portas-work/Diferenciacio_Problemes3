package version_escalar;

public abstract class BinaryOperator implements Function {
  protected Function left;
  protected Function right;

  public BinaryOperator (Function left, Function right) {
    this.left = left;
    this.right = right;
  }

  public abstract DualNumber evaluate (DualNumber dn);
}
