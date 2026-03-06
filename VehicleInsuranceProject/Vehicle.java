class Vehicle {
    String brand;
    int year;
    double basePremium;

    Vehicle(String brand, int year, double basePremium) {
        this.brand = brand;
        this.year = year;
        this.basePremium = basePremium;
    }

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturing Year: " + year);
    }

    double calculatePremium() {
        return basePremium;
    }
}