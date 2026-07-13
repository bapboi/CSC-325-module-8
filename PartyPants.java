// party implementation of pants

public class PartyPants implements Pants {
  @Override
  public void wear() {
    System.out.println("party pants");
  }

  @Override
  public Variant getVariant() {
    return Variant.PARTY;
  }
}
