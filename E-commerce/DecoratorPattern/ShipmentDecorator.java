package DecoratorPattern;

import FactoryMethodPattern.Shipment;

public abstract class  ShipmentDecorator implements Shipment  {

    protected Shipment wrappedShipment ; 

    public ShipmentDecorator(Shipment Shipment){
        this.wrappedShipment = Shipment ;
    }

     @Override
    public String getInfo() {
        return  wrappedShipment.getInfo() ;
    }

    @Override
    public double getCost() {
       return wrappedShipment.getCost() ;
    }

}
