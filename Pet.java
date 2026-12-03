package virtualpet;

import java.util.ArrayList;
import java.util.List;

class Pet {
    final String name;
    private int hunger = 50;
    private int thirst = 50;
    private int happiness = 50;
    private int energy = 50;
    private PetState state = PetState.AWAKE;
    private Description appearance;
    private final List<StatObserver> observers = new ArrayList<>();

    Pet(String name) {
        this.name = name;
        appearance = () -> name;
    }

    void care(Care action) {
        state.handle(this, action);
    }

    void toggleSleep() {
        state = state.next();

        if (state == PetState.AWAKE) {
            energy = limit(energy + 30);
            notifyObservers();
        }
    }

    void applyCare(Care action) {
        switch (action) {
            case FEED:
                hunger = limit(hunger - 15);
                happiness = limit(happiness + 5);
                System.out.println("You fed " + name + ".");
                break;
            case PLAY:
                happiness = limit(happiness + 20);
                energy = limit(energy - 15);
                hunger = limit(hunger + 15);
                thirst = limit(thirst + 15);
                System.out.println("You played with " + name + ".");
                break;
            case WATER:
                thirst = limit(thirst - 25);
                System.out.println(name + " drank water.");
                break;
        }

        notifyObservers();
    }

    private int limit(int value) {
        return Math.max(0, Math.min(100, value));
    }

    void addObserver(StatObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers() {
        for (StatObserver observer : observers) {
            observer.update(hunger, thirst, energy);
        }
    }

    void wear(String item) {
        appearance = new Clothing(appearance, item);
    }

    String status() {
        return appearance.describe() + " | " + state
            + "\nHunger " + hunger
            + " | Thirst " + thirst
            + " | Happiness " + happiness
            + " | Energy " + energy;
    }
}
