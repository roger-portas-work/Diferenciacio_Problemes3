package version_escalar;

public class Constant implements Function {
  private double value;

  public Constant (double value) {
    this.value = value;
  }

  public DualNumber evaluate (DualNumber dn) {
    return new DualNumber (this.value, 0.0);
  }
}
