package eStore;

public class Item {
    public String product;
    public int quantity;

    public Item(String product, int quantity){
        this.product = product;
        this.quantity = quantity;
    }

    public String getItemName(){
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
}