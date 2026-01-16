package ObjectParameters_Demo;

public class Cupcake {

    String flavor;
    boolean sprinkles;

    public Cupcake(String type, boolean hasSprinkles) { 
    flavor = type; 
    sprinkles = hasSprinkles; 
    }

    // Copy constructor
    public Cupcake(Cupcake cupcake) {
        flavor = cupcake.flavor;
        sprinkles = cupcake.sprinkles;
    }
}