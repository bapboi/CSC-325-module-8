// casual implementation of shoes with variant
public class CasualShoes implements Shoes {
  @Override
  public void wear() {
    System.out.println("casual shoes");
  }

  @Override
  public Variant getVariant() {
    return Variant.CASUAL;
  }
}
