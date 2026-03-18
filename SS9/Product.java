package SS9;

public abstract class Product {
    private String id;
    private String name;
    private double price;
    protected Product(String id, String name, double price) {
        this.id=id;
        this.name=name;
        this.price=price;
    }
    public String getId(){
        return id;
    }
    public void setId(String id) {
        this.id=id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price=price;
    }

    protected String getBasicInfo() {
        return String.format("ID: %s | Ten: %s | Gia: %.2f", id,name,price);
    }
    public abstract void displayInfo();
}
