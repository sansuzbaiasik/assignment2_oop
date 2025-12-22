public abstract class Vehicle implements Servicable {
    private int id;
    private static int idGen = 1;
    private String model;
    private int year;
    private double basePrice;

    protected Vehicle(String model, int year, double basePrice) {
        this.id = idGen++;
        setModel(model);
        setYear(year);
        setBasePrice(basePrice);
    }

    public int getId() { return id; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public double getBasePrice() { return basePrice; }

    public void setModel(String model) {
        if (model == null || model.isEmpty()) throw new IllegalArgumentException();
        this.model = model;
    }

    public void setYear(int year) {
        if (year < 1886 || year > 2026) throw new IllegalArgumentException();
        this.year = year;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice <= 0) throw new IllegalArgumentException();
        this.basePrice = basePrice;
    }

    public int getAge(int currentYear) {
        return currentYear - this.year;
    }

    public abstract double calculateInsuranceFee();

    @Override
    public String toString() {
        return "ID: " + id + ", Model: " + model + ", Year: " + year + ", Price: " + basePrice;
    }
}