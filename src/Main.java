import entity.Product;
import manager.ProductDatabase;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ProductDatabase productDatabase = new ProductDatabase();
        productDatabase.getProducts();
        Scanner sc = new Scanner(System.in);
        int choose;
        while (true) {
            System.out.print("""
                    ---------------------- QUẢN LÝ SẢN PHẨM ----------------------
                    1. Thêm mới sản phẩm
                    2. Xem danh sách sản phẩm
                    3. Cập nhật thông tin sản phẩm
                    4. Xoá sản phẩm
                    5. Thoát
                    -----------------------------------------------------------------------
                    Lựa chọn của bạn: """);
            choose = Integer.parseInt(sc.nextLine());
            switch (choose) {
                case 1:
                    System.out.println("Chon kieu san pham");
                    System.out.println("1. PhysicalProduct");
                    System.out.println("2. DigitalProduct");
                    break;
                case 2:
                    for (Product e : productDatabase.getProducts()) {
                        System.out.println(e.displayInfo());
                    }
                    break;
                case 3:

                    break;
                case 4:
                    System.out.print("Mời nhập id sản phẩm cần xóa: ");
                    String id = sc.nextLine();
                    productDatabase.deleteProduct(id);
                    break;
                case 5:
                    return;
            }
        }
    }
}