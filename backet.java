import java.util.ArrayList;
import java.util.List;

public class backet {
    private List<String> inventory;

    public backet(){
        this.inventory = new ArrayList<>();
    }

    public void addProduct(String product) {
        this.inventory.add(product);
    }

    public String describe() {
        return "-- Примите корзину с " + String.join(", ", inventory) + ".";
                
    }
}
