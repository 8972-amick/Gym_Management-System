// RegularMember class which is a subclass of GymMember
public class RegularMember extends GymMember {

    // Private attributes for RegularMember 
    private final int attendanceLimit = 30; //constant 
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;

    // Constructor
    public RegularMember(int id, String name, String location, String phone, String email,
                         String gender, String DOB, String membershipStartDate, String referralSource) {
        // Calling the superclass constructor
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);

        // Setting specific attributes for RegularMember
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = "";
        this.referralSource = referralSource;
    }

    // Accessor methods for regularmember
    public int getAttendanceLimit() {
        return attendanceLimit;
    }

    public boolean isEligibleForUpgrade() {
        return isEligibleForUpgrade;
    }

    public String getRemovalReason() {
        return removalReason;
    }

    public String getReferralSource() {
        return referralSource;
    }

    public String getPlan() {
        return plan;
    }

    public double getPrice() {
        return price;
    }

    // Overriding abstract method from GymMember class for attendance
    @Override
    public void markAttendance() {
        attendance++; // Increment attendance
        loyaltyPoints += 5; // Add 5 loyalty points each time attendance is marked

        // Check if the member has reached the attendance limit
        if (attendance >= attendanceLimit) {
            isEligibleForUpgrade = true; // Member is eligible for upgrade
        }
    }

    // Method to show the price package
    public double getPlanPrice(String plan) {
        switch (plan.toLowerCase()) {
            case "basic":
                return 6500;
            case "standard":
                return 12500;
            case "deluxe":
                return 18500;
            default:
                return -1; // Return -1 if the plan is invalid
        }
    }

    // Method to upgrade the plan
    public String upgradePlan(String newPlan) {
        if (getPlanPrice(newPlan) == -1) {
            return "Invalid plan. Please choose a valid plan.";
        }
        
        if (newPlan.equals(plan)) {
            return "You are already subscribed to the " + plan + " plan.";
        }

        if (isEligibleForUpgrade) {
            this.plan = newPlan;
            this.price = getPlanPrice(newPlan);
            return "Your plan has been upgraded to " + plan + " with a price of " + price;
        } else {
            return "You are not eligible for an upgrade yet.";
        }
    }

    // Method to reset the RegularMember's status
    public void revertRegularMember(String removalReason) {
        // Call the superclass resetMember() method to reset status
        super.resetMember();
        
        // Reset specific attributes for RegularMember
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = removalReason;
    }

    // Overridden display method to show details of RegularMember
    @Override
    public void display() {
        // Call the display method of the superclass to display common attributes
        super.display();
        
        // Display the specific attributes of RegularMember
        System.out.println("Plan: " + plan);
        System.out.println("Price: " + price);
        
        if (!removalReason.isEmpty()) {
            System.out.println("Removal Reason: " + removalReason);
        }
    }
}


