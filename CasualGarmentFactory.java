// garment factory to create casual clothes
public class CasualGarmentFactory implements GarmentFactory {
  @Override
  public Top createTop() {
    return new CasualTop();
  }

  @Override
  public Pants createPants() {
    return new CasualPants();
  }

  @Override
  public Shoes createShoes() {
    return new CasualShoes();
  }
}
