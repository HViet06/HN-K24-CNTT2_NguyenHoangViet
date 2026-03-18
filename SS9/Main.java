package SS9;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ProductDatabase database = ProductDatabase.getInstance();
    public static void main(String[] args) {
        boolean isRunning = true;
        while (isRunning) {
            printMenu();
            int choice = readInt("Lua chon cua ban: ");
            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    showProducts();
                    break;
                case 3:
                    updateProduct();
                    break;
                case 4:
                    deleteProduct();
                    break;
                case 5:
                    isRunning = false;
                    System.out.println("Da thoat chuong trinh");
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n---------------------- QUAN LY SAN PHAM ----------------------");
        System.out.println("1. Them moi san pham");
        System.out.println("2. Xem danh sach san pham");
        System.out.println("3. Cap nhat thong tin san pham");
        System.out.println("4. Xoa san pham");
        System.out.println("5. Thoat");
        System.out.println("--------------------------------------------------------------");
    }

    private static void addProduct() {
        Product product = readProductData();
        if (database.addProduct(product)) {
            System.out.println("Them san pham thanh cong");
        } else {
            System.out.println("ID da ton tai. Khong the them san pham.");
        }
    }

    private static void showProducts() {
        List<Product> products = database.getProducts();
        if (products.isEmpty()) {
            System.out.println("Danh sach san pham dang trong.");
            return;
        }

        System.out.println("Danh sach san pham:");
        for (Product product : products) {
            product.displayInfo();
        }
    }

    private static void updateProduct() {
        String id = readNonEmptyString("Nhap ID san pham can cap nhat: ");
        Product existingProduct = database.findById(id);

        if (existingProduct == null) {
            System.out.println("Khong tim thay san pham voi ID: " + id);
            return;
        }

        Product updatedProduct = readProductData(id);
        if (database.updateProduct(updatedProduct)) {
            System.out.println("Cap nhat san pham thanh cong.");
        } else {
            System.out.println("Cap nhat san pham that bai.");
        }
    }

    private static void deleteProduct() {
        String id = readNonEmptyString("Nhap ID san pham can xoa: ");
        if (database.deleteProduct(id)) {
            System.out.println("Xoa san pham thanh cong.");
        } else {
            System.out.println("Khong tim thay san pham voi ID: " + id);
        }
    }

    private static Product readProductData() {
        return readProductData(null);
    }

    private static Product readProductData(String fixedId) {
        int type = readProductType();
        String id = fixedId != null ? fixedId : readNonEmptyString("Nhap ID san pham: ");
        String name = readNonEmptyString("Nhap ten san pham: ");
        double price = readPositiveDouble("Nhap gia san pham: ");
        if (type == 1) {
            double weight = readPositiveDouble("Nhap trong luong (kg): ");
            return ProductFactory.createProduct(type, id, name, price, weight);
        }

        double sizeInMb = readPositiveDouble("Nhap dung luong (MB): ");
        return ProductFactory.createProduct(type, id, name, price, sizeInMb);
    }

    private static int readProductType() {
        while (true) {
            System.out.println("Chon loai san pham:");
            System.out.println("1. Physical Product");
            System.out.println("2. Digital Product");
            int type = readInt("Nhap loai: ");

            if (type == 1 || type == 2) {
                return type;
            }
            System.out.println("Loai san pham khong hop le");
        }
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Vui long nhap so nguyen hop le");
            }
        }
    }
    private static double readPositiveDouble(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (value>0){
                    return value;
                }
                System.out.println("gia tri phai > 0");
            } catch (NumberFormatException exception) {
                System.out.println("Vui long nhap so hop le");
            }
        }
    }
    private static String readNonEmptyString(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()){
                return input;
            }
            System.out.println("Du lieu khong duoc de trong");
        }
    }
}