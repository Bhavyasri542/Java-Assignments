import java.util.Date;

// Parent Class
class Order {

    protected String orderId;
    protected double totalAmount;
    protected String orderDate;

    // Parent Constructor
    public Order(String orderId, double totalAmount) {
        this.orderId = orderId;
        this.totalAmount = totalAmount;
        this.orderDate = new Date().toString();

        System.out.println("Order Created: " + orderId);
    }

    // Parent Method
    public double calculateDiscount() {
        // Base Discount: 5%
        return totalAmount * 0.05;
    }

    public void displayOrder() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Amount: ₹" + totalAmount);
        System.out.println("Date: " + orderDate);
    }
}

// Child Class
class PremiumOrder extends Order {

    protected String membershipTier;

    public PremiumOrder(String orderId, double totalAmount, String membershipTier) {
        super(orderId, totalAmount);

        this.membershipTier = membershipTier;

        System.out.println("Premium Membership: " + membershipTier);
    }

    @Override
    public double calculateDiscount() {

        double baseDiscount = super.calculateDiscount();
        double premiumDiscount = totalAmount * 0.10;

        return baseDiscount + premiumDiscount;
    }

    @Override
    public void displayOrder() {

        super.displayOrder();
        System.out.println("Membership: " + membershipTier);
    }
}

// Grandchild Class
class GoldPremiumOrder extends PremiumOrder {

    private double cashback;

    public GoldPremiumOrder(String orderId, double totalAmount, String membershipTier) {
        super(orderId, totalAmount, membershipTier);

        this.cashback = totalAmount * 0.05;

        System.out.println("Gold Premium Order Created");
    }

    @Override
    public double calculateDiscount() {

        double discount = super.calculateDiscount();
        double goldDiscount = totalAmount * 0.05;

        double finalDiscount = discount + goldDiscount;

        System.out.println("Final Discount: ₹" + finalDiscount);

        return finalDiscount;
    }

    @Override
    public void displayOrder() {

        super.displayOrder();

        System.out.println("Cashback: ₹" + cashback);
    }
}

// Main Class
public class EcommerceApp2 {

    public static void main(String[] args) {

        GoldPremiumOrder order =
                new GoldPremiumOrder("ORD101", 1000, "Gold");

        order.displayOrder();
        order.calculateDiscount();
    }
}