package factory;

import entity.DigitalProduct;
import entity.PhysicalProduct;
import entity.Product;

public class ProductFactory {
    public Product creatProduct(String type){
        if(type.trim().toLowerCase().equals("physical")){
            return new PhysicalProduct();
        }
        return new DigitalProduct();
    }
}
