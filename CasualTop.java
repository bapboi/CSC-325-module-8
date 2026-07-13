// casual implementation of top with variant
public class CasualTop implements Top {
  @Override
  public void wear() {
    System.out.println("casual top");
  }

  @Override
  public Variant getVariant() {
    return Variant.CASUAL;
  }
}
