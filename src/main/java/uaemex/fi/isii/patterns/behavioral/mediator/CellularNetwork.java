package uaemex.fi.isii.patterns.behavioral.mediator;

import uaemex.fi.isii.patterns.structural.Transport;

public class CellularNetwork implements TelecomNetwork{
    @Override
    public void enableCommunication(Transport transport) {
        System.out.println(transport.getNetwork()+":Enabling communication for " + transport.getClass().getSimpleName());
    }

    @Override
    public void requestPickup(Transport transport) {
        System.out.println(transport.getNetwork()+":Requesting pickup for " + transport.getClass().getSimpleName());
    }

    @Override
    public void requestStatus(Transport transport) {
        System.out.println(transport.getNetwork()+":Requesting status for " + transport.getClass().getSimpleName());
    }

    @Override
    public void requestDelivery(Transport transport) {
        System.out.println(transport.getNetwork()+":Requesting delivery for " + transport.getClass().getSimpleName());
    }

}
