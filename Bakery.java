package ObjectParameters_Demo;
// Importing the Cupcake class
public class Bakery {
    Cupcake bakeryCupcake;
    double price;
    String giveTotal;    

    public Bakery(Cupcake cupcakeType, double priceOf) {
        // Using the copy constructor
        Cupcake copy = new Cupcake(cupcakeType);
        bakeryCupcake = copy; 
        price = priceOf; 
        bakeryCupcake.flavor = "vanilla";
        giveTotal = "The " + bakeryCupcake.flavor + " cupcake is $" + price;
    }

    // Main method to test the Bakery class
    public static void main(String[] args) {
        Cupcake chocolateSprinkle = new Cupcake("chocolate", true);
        Bakery myBakery = new Bakery(chocolateSprinkle, 3.25);
        System.out.println("Our object sent as a parameter has a flavor of " + myBakery.bakeryCupcake.flavor);
        System.out.println("Our original object has a flavor of " + chocolateSprinkle.flavor);
    }
}
