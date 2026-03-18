package manager;

import entity.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductDatabase {
    private List<Product> products;

    public List<Product> getProducts() {
        if (products == null) {
            this.products = new ArrayList<>();
        }
        return products;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void updateProduct(Product product) {
        for (Product p : products) {
            if (p.getId().equals(product.getId())) {
                p = product;
                break;
            }
        }
    }

    public void deleteProduct(String id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {
                products.remove(products.get(i));
                System.out.println("Xoa thanh cong");
                return;
            }
        }
        System.out.println("Khong tim thay");
    }
}
