// professional implementation of top
public class ProfessionalTop implements Top {
  @Override
  public void wear() {
    System.out.println("professional top");
  }

  @Override
  public Variant getVariant() {
    return Variant.PROFESSIONAL;
  }
}
