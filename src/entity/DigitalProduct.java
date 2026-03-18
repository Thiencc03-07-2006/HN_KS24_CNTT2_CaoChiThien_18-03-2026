package entity;

public class DigitalProduct extends Product {
    double size;

    public DigitalProduct(String id, String name, double price, double size) {
        super(id, name, price);
        this.size = size;
    }

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        this.size = size;
    }

    @Override
    public String displayInfo() {
        return super.displayInfo() + String.format("\nSize: %.2f MB", size);
    }
}
