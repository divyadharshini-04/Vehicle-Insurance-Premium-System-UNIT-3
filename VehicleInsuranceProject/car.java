class Car extends Vehicle {
    String fuelType;
    boolean isLuxury;

    Car(String brand, int year, double basePremium, String fuelType, boolean isLuxury) {
        super(brand, year, basePremium);
        this.fuelType = fuelType;
        this.isLuxury = isLuxury;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Luxury Car: " + (isLuxury ? "Yes" : "No"));
    }

    @Override
    double calculatePremium() {
        double premium = basePremium;

        if (isLuxury) {
            premium += basePremium * 0.20;
        }

        if (fuelType.equalsIgnoreCase("Petrol")) {
            premium += basePremium * 0.10;
        }

        return premium;
    }
}