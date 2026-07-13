// party implementation of top
public class PartyTop implements Top {
  @Override
  public void wear() {
    System.out.println("party top");
  }

  @Override
  public Variant getVariant() {
    return Variant.PARTY;
  }

}
