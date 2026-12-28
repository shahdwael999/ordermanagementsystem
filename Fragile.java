package ordermanagement;

public class Fragile extends Product {
    private double packagingFee;

    public Fragile(String id, String name, double baseprice, double packagingFee) {
        super(id, name, baseprice);

        if (packagingFee >= 0) {
            this.packagingFee = packagingFee;
        } else {
            throw new IllegalArgumentException("Packaging fee must be 0 or more");
        }
    }

    @Override
    public double calculateItemTotal(int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Invalid quantity");
        }

        return (getBaseprice() + packagingFee) * quantity;
    }

    @Override
    public String getPricingNote() {
        return "+ " + String.format("%.2f", packagingFee)
                + " packaging fee per unit";
    }
}