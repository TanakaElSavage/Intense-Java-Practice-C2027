public class MobileMoneyPayment implements Payment {
    @Override
    public void processPayment(double amount){
        System.out.println("Processing "+amount+" GHC via credit momo");
    }
}
