package SS9;

public class ProductFactory {
    public static Product createProduct(int type, String id, String name, double price, double extraValue) {
        if(type==1){
            return new PhysicalProduct(id, name, price,extraValue);
        }
        if(type==2){
            return new DigitalProduct(id, name, price, extraValue);
        }
        throw new IllegalArgumentException("Loai san pham khong hop le");
    }
}
