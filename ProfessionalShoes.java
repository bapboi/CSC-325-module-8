// professional implementation of shoes
public class ProfessionalShoes implements Shoes {
  @Override
  public void wear() {
    System.out.println("professional shoes");
  }

  @Override
  public Variant getVariant() {
    return Variant.PROFESSIONAL;
  }
}
