package uaemex.fi.isii.patterns;

import uaemex.fi.isii.patterns.singleton.Singleton;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        // NO VASingleton sing =  new Singleton();
        Singleton singleton = null;
        System.out.println("Valor inicial=" + singleton);
        singleton = Singleton.getInstance();
        System.out.println("Valor nuevo=" + singleton);
        singleton = Singleton.getInstance();
        System.out.println("Valor nuava instacnia=" + singleton);
    }
}