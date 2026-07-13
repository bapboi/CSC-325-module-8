// party implementation of shoes
public class PartyShoes implements Shoes {
  @Override
  public void wear() {
    System.out.println("party shoes");
  }

  @Override
  public Variant getVariant() {
    return Variant.PARTY;
  }
}
