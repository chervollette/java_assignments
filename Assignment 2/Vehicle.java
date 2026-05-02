public class Vehicle {

    // Private Data Members
    private String brandName;
    private String modelName;
    private double price;
    private String fuelType;

    // Default Constructor
    public Vehicle() {
        brandName = "Unknown";
        modelName = "Unknown";
        price = 0.0;
        fuelType = "Petrol";
    }

    // Parameterized Constructor
    public Vehicle(String brandName, String modelName, double price, String fuelType) {
        this.brandName = brandName;
        this.modelName = modelName;
        this.price = price;
        this.fuelType = fuelType;
    }

    // Copy Constructor
    public Vehicle(Vehicle v) {
        this.brandName = v.brandName;
        this.modelName = v.modelName;
        this.price = v.price;
        this.fuelType = v.fuelType;
    }

    // Getters
    public String getBrandName() {
        return brandName;
    }

    public String getModelName() {
        return modelName;
    }

    public double getPrice() {
        return price;
    }

    public String getFuelType() {
        return fuelType;
    }

    // Setters
    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    // Methods
    public void start() {
        System.out.println(brandName + " started.");
    }

    public void stop() {
        System.out.println(brandName + " stopped.");
    }

    public void drive() {
        System.out.println(brandName + " is driving.");
    }

    public float changeSpeed(float currentSpeed) {
        return currentSpeed + 20;
    }

    public float calcMileage(float distance, float fuelUsed) {
        float baseMileage = distance / fuelUsed;

        if (fuelType.equalsIgnoreCase("Petrol")) {
            return baseMileage;
        } else if (fuelType.equalsIgnoreCase("Diesel")) {
            return baseMileage + 5;
        } else if (fuelType.equalsIgnoreCase("Electric")) {
            return baseMileage + 20;
        } else if (fuelType.equalsIgnoreCase("Hybrid")) {
            return baseMileage + 10;
        } else {
            return baseMileage;
        }
    }
}