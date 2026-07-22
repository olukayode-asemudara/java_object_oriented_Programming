package eStore;

public class Product {
    private String productId;
    private String productName;
    private double productPrice;
    private String productDescription;
    private ProductCategory category;

    public Product(String productId, String productName, double productPrice, String productDescription, ProductCategory category){
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productDescription = productDescription;
        this.category = category;
    }

    public String getProductName(){
        return productName;
    }
}