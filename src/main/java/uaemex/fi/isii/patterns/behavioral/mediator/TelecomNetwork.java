package uaemex.fi.isii.patterns.behavioral.mediator;

import uaemex.fi.isii.patterns.structural.Transport;

public interface TelecomNetwork{
    void enableCommunication(Transport transport);
    void requestPickup(Transport transport);
    void requestStatus(Transport transport);
    void requestDelivery(Transport transport);
}
