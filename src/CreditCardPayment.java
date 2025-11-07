public class CreditCardPayment implements Payment{
    public void processPayment(double amount){
        System.out.println("Processing "+amount+" GHC via credit card");
    }
}
