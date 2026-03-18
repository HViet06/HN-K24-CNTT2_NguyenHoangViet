package SS9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductDatabase {
    private static final ProductDatabase INSTANCE = new ProductDatabase();
    private final List<Product> products = new ArrayList<>();
    private ProductDatabase(){}
    public static ProductDatabase getInstance() {
        return INSTANCE;
    }
    public boolean addProduct(Product product) {
        if (findById(product.getId()) != null) {
            return false;
        }
        products.add(product);
        return true;
    }
    public boolean updateProduct(Product updatedProduct) {
        for (int i=0; i<products.size(); i++) {
            if (products.get(i).getId().equalsIgnoreCase(updatedProduct.getId())) {
                products.set(i, updatedProduct);
                return true;
            }
        }
        return false;
    }
    public boolean deleteProduct(String id) {
        Product product = findById(id);
        if (product==null){
            return false;
        }
        products.remove(product);
        return true;
    }
    public List<Product> getProducts() {
        return Collections.unmodifiableList(products);
    }
    public Product findById(String id) {
        for (Product product : products) {
            if (product.getId().equalsIgnoreCase(id)) {
                return product;
            }
        }
        return null;
    }
}