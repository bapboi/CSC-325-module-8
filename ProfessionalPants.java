// professional implementation of pants 
public class ProfessionalPants implements Pants {
  @Override
  public void wear() {
    System.out.println("professional pants");
  }

  @Override
  public Variant getVariant() {
    return Variant.PROFESSIONAL;
  }
}
