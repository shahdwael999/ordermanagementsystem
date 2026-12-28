package ordermanagement;

public class Regular extends Product {


    public Regular(String id, String name, double baseprice) {
        super(id, name, baseprice);
    }


    public double calculateItemTotal(int quantity) {

        if (quantity < 1) {
            throw new IllegalArgumentException("Invalid quantity");
        }

        return getBaseprice() * quantity;
    }
    public String getPricingNote() {
        return "Standard price";
    }

}

