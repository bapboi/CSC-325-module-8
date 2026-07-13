// garment factory implementation to create professional clothes
public class ProfessionalGarmentFactory implements GarmentFactory {
  @Override
  public Top createTop() {
    return new ProfessionalTop();
  }

  @Override
  public Pants createPants() {
    return new ProfessionalPants();
  }

  @Override
  public Shoes createShoes() {
    return new ProfessionalShoes();
  }
}
