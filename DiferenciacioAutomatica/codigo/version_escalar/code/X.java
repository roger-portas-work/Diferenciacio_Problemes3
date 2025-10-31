package version_escalar;

public class X implements Function {
  public X() {

  }

  public DualNumber evaluate (DualNumber dn) {
    return new DualNumber(dn.u, 1.0);
  }
}
