// Subclass PremiumMember extending GymMember
public class PremiumMember extends GymMember {
    private double premiumCharge = 50000.0;
    private String personalTrainer;
    private boolean isFullPayment = false;
    private double paidAmount = 0.0;
    private double discountAmount = 0.0;

    // Constructor for PremiumMember class
    public PremiumMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String personalTrainer) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.personalTrainer = personalTrainer;
    }

    // Accessor methods for PremiumMember
    public double getPremiumCharge() {
        return premiumCharge;
    }

    public String getPersonalTrainer() {
        return personalTrainer;
    }

    public boolean getIsFullPayment() {
        return isFullPayment;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    // Method to pay due amount
    public String payDueAmount(double amount) {
        if (isFullPayment) {
            return "Payment already full.";
        }
        if (paidAmount + amount > premiumCharge) {
            return "Paid amount exceeds the premium charge.";
        }

        paidAmount += amount;

        if (Math.abs(paidAmount - premiumCharge) < 0.0001) {
            isFullPayment = true;
        }

        double remainingAmount = premiumCharge - paidAmount;
        return "Payment successful. Remaining amount to be paid: " + remainingAmount;
    }

    // Method to calculate discount
    public void calculateDiscount() {
        if (isFullPayment) {
            discountAmount = 0.1 * premiumCharge; // 10% discount
            System.out.println("Discount applied: " + discountAmount);
        } else {
            discountAmount = 0.0;
            System.out.println("No discount as payment is not full.");
        }
    }

    // Method to revert PremiumMember details
    public void revertPremiumMember() {
        super.resetMember();
        personalTrainer = "";
        isFullPayment = false;
        paidAmount = 0.0;
        discountAmount = 0.0;
    }

    // Overridden attendance behavior for premium members
    @Override
    public void markAttendance() {
        attendance++;
        // Premium members earn more loyalty points
        loyaltyPoints += 10;
        if (attendance > 0) {
            activeStatus = true;
        }
    }

    // Method to display PremiumMember details
    @Override
    public void display() {
        super.display();
        System.out.println("Personal Trainer: " + personalTrainer);
        System.out.println("Paid Amount: " + paidAmount);
        System.out.println("Full Payment Status: " + (isFullPayment ? "Yes" : "No"));

        double remainingAmount = premiumCharge - paidAmount;
        System.out.println("Remaining Amount to be Paid: " + remainingAmount);

        if (isFullPayment) {
            System.out.println("Discount Amount: " + discountAmount);
        }
    }

    @Override
    public String toString() {
        return "PremiumMember{" + "id=" + id + ", name='" + name + '\'' + ", trainer='" + personalTrainer + '\'' + '}';
    }

}
