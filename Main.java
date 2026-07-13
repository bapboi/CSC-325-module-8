// runner for garment model 
// implements a system of implementable tops, pants and shoes 
// that can be adopted into expandable variants and compared.
// all clothes are created from factory types, which contain methods to 
// create instances of each family of clothing from a variant
// and an outfit class to create a new outfit from the same family 
// to simulate someone purchasing an entire three piece 
public class Main {

  public static void main(String args[]) {
    factoryRunner(new ProfessionalGarmentFactory());
    factoryRunner(new CasualGarmentFactory());
    factoryRunner(new PartyGarmentFactory());
    individualRunner(new ProfessionalGarmentFactory(), new CasualGarmentFactory());
    individualRunner(new PartyGarmentFactory(), new PartyGarmentFactory());
  }

  public static void factoryRunner(GarmentFactory factory) {
    Outfit outfit = new Outfit(
        factory.createTop(),
        factory.createPants(),
        factory.createShoes());

    outfit.wear();
    if (outfit.isMatching()) {
      System.out.println("matching");
    } else {
      System.out.println("not matching");
    }
    System.out.println("----------------------");
  }

  public static void individualRunner(GarmentFactory fac1, GarmentFactory fac2) {
    Top top1 = fac1.createTop();
    Top top2 = fac2.createTop();
    Pants pants1 = fac1.createPants();
    Pants pants2 = fac2.createPants();
    Shoes shoes1 = fac1.createShoes();
    Shoes shoes2 = fac2.createShoes();
    if (top1.getVariant().equals(top2.getVariant())) {
      System.out.println("tops are same variant");
    } else {
      System.out.println("tops are not same variant");
    }
    if (top1.getVariant().equals(shoes2.getVariant())) {
      System.out.println("top is same variant as shoe");
    } else {
      System.out.println("top is not same variant as shoe");
    }
  }
}
