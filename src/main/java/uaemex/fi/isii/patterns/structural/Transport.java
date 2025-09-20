package uaemex.fi.isii.patterns.structural;

import uaemex.fi.isii.patterns.behavioral.mediator.TelecomNetwork;

public interface Transport {
    void deliver();

    TelecomNetwork getNetwork();
}
