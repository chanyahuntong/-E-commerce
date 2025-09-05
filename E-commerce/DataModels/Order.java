package DataModels;
import java.util.List;


public record Order(String orderId, List<product> products, String customerEmail) {

    public double getTotalPrice() {
        double total = 0 ;
        for ( product p : products ){
            total += p.price();
        }

        return total;

    }
}
