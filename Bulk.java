package ordermanagement;

public class Bulk extends Product {

    private int bulkThreshold;
    private int discountPercent;

    public Bulk(String id, String name, double baseprice,
                int bulkThreshold, int discountPercent) {

        super(id, name, baseprice);

        if (bulkThreshold >= 2) {
            this.bulkThreshold = bulkThreshold;
        } else {
            throw new IllegalArgumentException("Bulk threshold must be at least 2");
        }

        if (discountPercent > 0 && discountPercent <= 50) {
            this.discountPercent = discountPercent;
        } else {
            throw new IllegalArgumentException("Invalid discount percentage");
        }
    }

    @Override
    public double calculateItemTotal(int quantity) {

        if (quantity < 1) {
            throw new IllegalArgumentException("Invalid quantity");
        }

        double total = getBaseprice() * quantity;

        if (quantity >= bulkThreshold) {
            total = total - (total * discountPercent / 100);
        }

        return total;
    }

    @Override
    public String getPricingNote() {
        return discountPercent + "% off when buying "
                + bulkThreshold + " or more";
    }
}
