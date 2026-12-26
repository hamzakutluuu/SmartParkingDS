public class SubscriptionPass {
    private final String licensePlate;
    private final double discountRatio;

    public SubscriptionPass(String licensePlate, double discountRatio) {
        this.licensePlate = licensePlate.toUpperCase();
        this.discountRatio = Math.max(0.0, Math.min(0.9, discountRatio));
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public double applyDiscount(double amount) {
        return amount * (1.0 - discountRatio);
    }
}
