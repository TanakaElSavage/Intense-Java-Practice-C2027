public class PaymentSystem {
    static void makePayment(Payment p, double amount){
        p.processPayment(amount);
    }
    public static void main(String[] args){
        makePayment(new MobileMoneyPayment(),500);
        makePayment(new CreditCardPayment(),200);
    }
}
