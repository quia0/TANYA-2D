package internalpage;

public class CartItem {
    String name;
    double price;
    int qty;
    String imgPath;

    public CartItem(String name, double price, int qty, String imgPath) {
        this.name = name;
        this.price = price;
        this.qty = qty;
        this.imgPath = imgPath;
    }
}