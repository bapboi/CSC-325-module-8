// casual implementation of pants with variant
public class CasualPants implements Pants {
  @Override
  public void wear() {
    System.out.println("casual pants");
  }

  @Override
  public Variant getVariant() {
    return Variant.CASUAL;
  }
}
