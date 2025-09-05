import java.util.List;

import DataModels.*;
import DecoratorPattern.*;
import FactoryMethodPattern.*;
import ObserverPattern.*;
import StrategyPattern.*;

public class TestRunner {
    public static void main(String[] args) {

        System.out.println(" ---E-commerce System --- ");
        product a = new product("001", "pen", 100) ;
        product b = new product("002", "milk", 150) ;
        Order myOrder = new Order("ORD-001",List.of(a,b), "gg@gmail.com") ;

        OrderCalculator calculator = new OrderCalculator() ;
        ShipmentFactory shipmentFactory = new ShipmentFactory() ;
        OrderProcessor OrderProcessor = new OrderProcessor() ;

        InventoryService inventory = new InventoryService() ;
        EmailServic emailer = new EmailServic() ;
        OrderProcessor.register(emailer) ;
        OrderProcessor.register(inventory) ;

        System.out.println("\n --- 2.Tasting Strategy Pattern (Discounts) ---");
        double 

    }
}