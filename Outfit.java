// outfit class to create a matching instance of a family
public class Outfit {
  private Top top;
  private Pants pants;
  private Shoes shoes;

  public Outfit(Top top, Pants pants, Shoes shoes) {
    this.top = top;
    this.pants = pants;
    this.shoes = shoes;
  }

  public boolean isMatching() {
    return top.getVariant().equals(pants.getVariant()) && pants.getVariant().equals(shoes.getVariant());
  }

  public void wear() {
    top.wear();
    pants.wear();
    shoes.wear();
  }
}
