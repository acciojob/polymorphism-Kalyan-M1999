package com.driver;

class Vehicle {

    public String getVehicleName() {
        return "Generic Vehicle";
    }

    public int getVehicleCapacity() {
        return 0;
    }
}

class Car extends Vehicle {

    private String name;
    private int capacity;

    public Car(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    @Override
    public String getVehicleName() {
        return name;
    }

    @Override
    public int getVehicleCapacity() {
        return capacity;
    }
}

class F1 extends Vehicle {

    private String name;
    private int capacity;

    public F1(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    @Override
    public String getVehicleName() {
        return name;
    }

    @Override
    public int getVehicleCapacity() {
        return capacity;
    }
}

public class Main {

    public static void main(String[] args) {

        Vehicle car = new Car("BMW", 5);
        Vehicle f1 = new F1("Ferrari F1", 1);

        System.out.println(car.getVehicleName() + " Capacity: " + car.getVehicleCapacity());
        System.out.println(f1.getVehicleName() + " Capacity: " + f1.getVehicleCapacity());
    }
}
