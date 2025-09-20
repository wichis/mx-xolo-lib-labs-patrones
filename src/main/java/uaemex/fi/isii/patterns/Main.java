package uaemex.fi.isii.patterns;

import uaemex.fi.isii.patterns.behavioral.mediator.CellularNetwork;
import uaemex.fi.isii.patterns.behavioral.mediator.MiniTruck;
import uaemex.fi.isii.patterns.behavioral.mediator.TelecomNetwork;
import uaemex.fi.isii.patterns.singleton.Singleton;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        // Usando el patron singleton
        // NO VA
        // Singleton singleton = new Singleton();
        //Singleton singleton = null;
        //System.out.println("Valor inicial=" + singleton);
        //singleton = Singleton.getInstance();
        //System.out.println("Valor nuevo=" + singleton);
        //singleton = Singleton.getInstance();
        //.out.println("Valor nuava instacnia=" + singleton);


        // Usando el patron de comportamiento mediator
        TelecomNetwork network = new CellularNetwork();



        MiniTruck transport1 = new MiniTruck(network, "Paquete1");
        MiniTruck trnasport2 = new MiniTruck(network, "Paquete2");

        // t0=10:00am
        transport1.notifyDeliver();

        // t2=10:05am
        trnasport2.notifyPick();

        transport1.notifyPick();

        // t3 =10:30am - 11:30am
        transport1.notifyStatus();
        trnasport2.notifyStatus();

        transport1.notifyDeliver();
        trnasport2.notifyDeliver();

    }
}