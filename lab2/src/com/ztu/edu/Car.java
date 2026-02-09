package com.ztu.edu;

public class Car {
    private String brand;
    private Engine engine;
    public Car(String brand) {
        this.brand = brand;
        this.engine = new Engine();
    }
    public boolean isEngineRunning() {
        return engine.isEngineWorks();
    }
    public class Engine {
        private boolean engineWorks;
        public void startEngine() {
            engineWorks = true;
            System.out.println("Engine started");
        }
        public void stopEngine() {
            engineWorks = false;
            System.out.println("Engine stopped");
        }
        public boolean isEngineWorks() {
            return engineWorks;
        }
    }
}
