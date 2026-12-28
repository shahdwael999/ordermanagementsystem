package ordermanagement;

public class CardPayment implements PaymentMethod{
    private String cardHolderName;
    private String cardNumber;
    private long availableLimit;

    public CardPayment(String cardNumber, String cardHolderName,long availableLimit) {

        if(cardHolderName == null||cardHolderName.isBlank()){
            throw new IllegalArgumentException("Invalid cardHolderName Must not be null or blank. ");
        }
        this.cardHolderName = cardHolderName;
        if (cardNumber.matches("\\d{16}")) {
            this.cardNumber = cardNumber;
        }
        else {
            throw new IllegalArgumentException("Invalid card number");
        }
        if (availableLimit > 0) {
            this.availableLimit = availableLimit;
        } else {
            throw new IllegalArgumentException("Available limit must be greater than 0");
        }

    }

    public String getName(){
        return "Card ending " + cardNumber.substring(12);
    }
     public double calculateFee(double orderTotal){
         return orderTotal * 0.02;
     }

      public boolean pay(double amount){
          if (amount <= availableLimit) {
              availableLimit -= amount;
              return true;
          }

          return false;

    }
}
