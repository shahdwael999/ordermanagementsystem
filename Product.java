package ordermanagement;

public abstract class Product {
    private String id;
    private String name;
    private double baseprice;

    public Product(String id,String name,double baseprice){
     if (id == null || id.isBlank()) {
        throw new IllegalArgumentException("Invalid product ID");
    }

    if (name == null || name.isBlank()) {
        throw new IllegalArgumentException("Invalid product name");
    }

    if ( baseprice<= 0) {
        throw new IllegalArgumentException("Base price must be greater than 0");
    }
        this.id = id;
        this.name = name;
        this.baseprice = baseprice;

    }
    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public double getBaseprice(){
        return baseprice;
    }
    public abstract double calculateItemTotal(int quantity);
    public abstract String getPricingNote();

}
