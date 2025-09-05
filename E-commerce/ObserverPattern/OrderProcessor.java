package ObserverPattern;

import java.util.ArrayList;

import DataModels.Order;

public class OrderProcessor{

    public ArrayList<OrderObserver> observers = new ArrayList<>() ;

    public void register(OrderObserver observer) {
        observers.add(observer);
    }

    public void unregister(OrderObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers(Order order){
        for (OrderObserver observer : observers ){
            observer.update(order);
        }
    }

    public void processOrder(Order order){
        System.out.println("\n processing Order " + order.orderId() + "...");
        // ตรรกะการประมวลผลสิ้นค้าอื่นๆ
        System.out.println(" Order processer sucessfull. ");

        //แจ้งเตือนผู้ติดตามทั้งหมด
        notifyObservers(order);
    }
}
