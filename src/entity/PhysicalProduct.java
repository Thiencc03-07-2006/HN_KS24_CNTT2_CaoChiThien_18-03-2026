package entity;

public class PhysicalProduct extends Product{
    double weight;

    public PhysicalProduct(String id, String name, double price, double weight) {
        super(id, name, price);
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }
    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public String displayInfo() {
        return super.displayInfo()+String.format("\nWeight: %.2f",weight);
    }
}
