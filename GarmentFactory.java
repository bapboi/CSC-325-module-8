// implementable factory for all variants, provides a structure
// to create clothing of any variant
public interface GarmentFactory {
  Top createTop();

  Pants createPants();

  Shoes createShoes();
}
