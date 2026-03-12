public class Customer {
    private String name;
    private String phone;
    private String packageType;
    private int minutesUsed;

    public Customer(String name, String phone, String packageType, int minutesUsed) {
        setName(name);
        setPhone(phone);
        setPackageType(packageType);
        setMinutesUsed(minutesUsed);
    }

    // Setters with Validation
    public void setPhone(String phone) {
        // Requirement: Validate phone length = 11 digits
        if (phone != null && phone.length() == 11) {
            this.phone = phone;
        } else {
            throw new IllegalArgumentException("Phone must be exactly 11 digits.");
        }
    }

    public void setMinutesUsed(int minutes) {
        // Requirement: Validate minutes >= 0
        if (minutes >= 0) {
            this.minutesUsed = minutes;
        } else {
            throw new IllegalArgumentException("Minutes used cannot be negative.");
        }
    }

    // Standard Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPackageType() { return packageType; }
    public void setPackageType(String packageType) { this.packageType = packageType; }

    public String getPhone() { return phone; }
    public int getMinutesUsed() { return minutesUsed; }
}