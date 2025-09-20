package uaemex.fi.isii.patterns.behavioral.mediator;

import uaemex.fi.isii.patterns.structural.Transport;

public class MiniTruck implements TelecomTransport, Transport {
    private TelecomNetwork network;
    private String packageId;

    public MiniTruck(TelecomNetwork network, String packageId) {
        this.network = network;
        this.packageId = packageId;
        network.enableCommunication(this);
    }

    // Temporal
    public TelecomNetwork getNetwork() {
        return this.network;
    }

    @Override
    public void notifyPick() {
        System.out.println("MiniTruck: Pickup requested.".concat(this.packageId));
        network.requestPickup(this);
    }

    @Override
    public void notifyStatus() {
        System.out.println("MiniTruck: Status requested.".concat(this.packageId));
        network.requestStatus(this);
    }

    @Override
    public void notifyDeliver() {
        System.out.println("MiniTruck: Delivery requested.".concat(this.packageId));
        network.requestDelivery(this);
    }

    @Override
    public void deliver() {
        System.out.println("Implementing deliver method for MiniTruck.".concat(this.packageId));
    }
}
