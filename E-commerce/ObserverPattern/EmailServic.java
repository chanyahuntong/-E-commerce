package ObserverPattern;

import DataModels.Order;

public class EmailServic implements OrderObserver  {

    @Override
    public void update(Order order) {
        System.out.println("Confirmation email sent to [customerEmail]" 
        + order.customerEmail() + " for order : " + order.orderId()) ;
    }
    
}
